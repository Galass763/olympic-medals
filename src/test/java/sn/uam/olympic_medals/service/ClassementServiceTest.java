package sn.uam.olympic_medals.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.uam.olympic_medals.dto.mapper.ClassementMapper;
import sn.uam.olympic_medals.dto.response.ClassementResponseDTO;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.MedailleRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@ExtendWith(MockitoExtension.class)
class ClassementServiceTest {

    @Mock
    private MedailleRepository medailleRepository;

    @Mock
    private PaysRepository paysRepository;

    @Mock
    private ClassementMapper classementMapper;

    @InjectMocks
    private ClassementServiceImpl classementService;

    private Pays pays;
    private Medaille medailleOr;
    private Medaille medailleArgent;
    private Medaille medailleBronze;

    @BeforeEach
    void setUp() {
        // Prépare un pays
        pays = new Pays();
        pays.setId(1L);
        pays.setCode("FRA");
        pays.setNom("France");

        // Prépare des médailles
        medailleOr = new Medaille();
        medailleOr.setType(Medaille.Type.OR);
        medailleOr.setPays(pays);

        medailleArgent = new Medaille();
        medailleArgent.setType(Medaille.Type.ARGENT);
        medailleArgent.setPays(pays);

        medailleBronze = new Medaille();
        medailleBronze.setType(Medaille.Type.BRONZE);
        medailleBronze.setPays(pays);
    }

    @Test
    void getStatsPays_WithExistingPays_ShouldReturnStats() {
        // Simule les médailles du pays
        List<Medaille> medailles = Arrays.asList(medailleOr, medailleArgent, medailleBronze);
        when(paysRepository.findById(1L)).thenReturn(Optional.of(pays));
        when(medailleRepository.findByPaysId(1L)).thenReturn(medailles);

        // Simule le DTO
        ClassementResponseDTO dto = new ClassementResponseDTO();
        dto.setPaysId(1L);
        dto.setPaysNom("France");
        dto.setMedaillesOr(1);
        dto.setMedaillesArgent(1);
        dto.setMedaillesBronze(1);
        dto.setTotalMedailles(3);
        dto.setPoints(6);  // 3+2+1

        when(classementMapper.toDto(pays, 1, 1, 1, 0)).thenReturn(dto);

        // Exécute
        ClassementResponseDTO result = classementService.getStatsPays(1L);

        // Vérifie
        assertThat(result).isNotNull();
        assertThat(result.getMedaillesOr()).isEqualTo(1);
        assertThat(result.getMedaillesArgent()).isEqualTo(1);
        assertThat(result.getMedaillesBronze()).isEqualTo(1);
        assertThat(result.getPoints()).isEqualTo(6);
    }

    @Test
    void getStatsPays_WithNonExistingPays_ShouldThrowException() {
        // Simule un pays inexistant
        when(paysRepository.findById(99L)).thenReturn(Optional.empty());

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> classementService.getStatsPays(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Pays non trouvé");
    }

    @Test
    void getStatsPays_WithNoMedals_ShouldReturnZeroStats() {
        // Simule un pays sans médailles
        when(paysRepository.findById(1L)).thenReturn(Optional.of(pays));
        when(medailleRepository.findByPaysId(1L)).thenReturn(Arrays.asList());

        ClassementResponseDTO dto = new ClassementResponseDTO();
        dto.setPaysId(1L);
        dto.setPaysNom("France");
        dto.setMedaillesOr(0);
        dto.setMedaillesArgent(0);
        dto.setMedaillesBronze(0);
        dto.setTotalMedailles(0);
        dto.setPoints(0);

        when(classementMapper.toDto(pays, 0, 0, 0, 0)).thenReturn(dto);

        // Exécute
        ClassementResponseDTO result = classementService.getStatsPays(1L);

        // Vérifie
        assertThat(result).isNotNull();
        assertThat(result.getTotalMedailles()).isEqualTo(0);
        assertThat(result.getPoints()).isEqualTo(0);
    }

    @Test
    void getClassement_ShouldReturnSortedByTotal() {
        // Teste le classement général
        List<Medaille> medailles = Arrays.asList(medailleOr, medailleArgent, medailleBronze);
        when(medailleRepository.findAll()).thenReturn(medailles);
        when(paysRepository.findById(1L)).thenReturn(Optional.of(pays));

        ClassementResponseDTO dto = new ClassementResponseDTO();
        dto.setPaysId(1L);
        dto.setPaysNom("France");
        dto.setMedaillesOr(1);
        dto.setMedaillesArgent(1);
        dto.setMedaillesBronze(1);
        dto.setTotalMedailles(3);
        dto.setPoints(6);

        when(classementMapper.toDto(pays, 1, 1, 1, 1)).thenReturn(dto);

        // Exécute
        List<ClassementResponseDTO> result = classementService.getClassement("total");

        // Vérifie
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getTotalMedailles()).isEqualTo(3);
    }
}

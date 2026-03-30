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
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.uam.olympic_medals.dto.mapper.PaysMapper;
import sn.uam.olympic_medals.dto.request.PaysRequestDTO;
import sn.uam.olympic_medals.dto.response.PaysResponseDTO;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.DuplicateResourceException;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.PaysRepository;

@ExtendWith(MockitoExtension.class)  // Active Mockito pour les tests
class PaysServiceTest {

    @Mock
    private PaysRepository paysRepository;  // Simule le repository

    @Mock
    private PaysMapper paysMapper;          // Simule le mapper

    @InjectMocks
    private PaysServiceImpl paysService;    // Injecte les mocks dans le service

    private Pays pays;                     // Donnée de test
    private PaysRequestDTO paysRequestDTO; // DTO de requête
    private PaysResponseDTO paysResponseDTO; // DTO de réponse

    @BeforeEach
    void setUp() {
        // Initialise les données avant chaque test
        pays = new Pays();
        pays.setId(1L);
        pays.setCode("FRA");
        pays.setNom("France");

        paysRequestDTO = new PaysRequestDTO();
        paysRequestDTO.setCode("FRA");
        paysRequestDTO.setNom("France");

        paysResponseDTO = new PaysResponseDTO();
        paysResponseDTO.setId(1L);
        paysResponseDTO.setCode("FRA");
        paysResponseDTO.setNom("France");
    }

    @Test
    void findAllList_ShouldReturnListOfPays() {
        // Simule la liste des pays
        List<Pays> paysList = Arrays.asList(pays);
        when(paysRepository.findAll()).thenReturn(paysList);
        when(paysMapper.toDto(pays)).thenReturn(paysResponseDTO);

        // Exécute
        List<PaysResponseDTO> result = paysService.findAll
        ();

        // Vérifie
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCode()).isEqualTo("FRA");
        verify(paysRepository).findAll();
    }

    @Test
    void findById_WithExistingId_ShouldReturnPays() {
        // Simule un pays trouvé par ID
        when(paysRepository.findById(1L)).thenReturn(Optional.of(pays));
        when(paysMapper.toDto(pays)).thenReturn(paysResponseDTO);

        // Exécute
        PaysResponseDTO result = paysService.findById(1L);

        // Vérifie
        assertThat(result).isNotNull();
        assertThat(result.getCode()).isEqualTo("FRA");
        verify(paysRepository).findById(1L);
    }

    @Test
    void findById_WithNonExistingId_ShouldThrowException() {
        // Simule un pays non trouvé
        when(paysRepository.findById(99L)).thenReturn(Optional.empty());

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> paysService.findById(99L))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void save_WithNewCode_ShouldCreatePays() {
        // Simule que le code n'existe pas
        when(paysRepository.existsByCode("FRA")).thenReturn(false);
        when(paysMapper.toEntity(paysRequestDTO)).thenReturn(pays);
        when(paysRepository.save(pays)).thenReturn(pays);
        when(paysMapper.toDto(pays)).thenReturn(paysResponseDTO);

        // Exécute
        PaysResponseDTO result = paysService.save(paysRequestDTO);

        // Vérifie
        assertThat(result).isNotNull();
        verify(paysRepository).save(pays);
    }

    @Test
    void save_WithExistingCode_ShouldThrowException() {
        // Simule que le code existe déjà
        when(paysRepository.existsByCode("FRA")).thenReturn(true);

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> paysService.save(paysRequestDTO))
            .isInstanceOf(DuplicateResourceException.class);
    }

    @Test
    void delete_WithExistingId_ShouldDeletePays() {
        // Simule que le pays existe
        when(paysRepository.existsById(1L)).thenReturn(true);
        doNothing().when(paysRepository).deleteById(1L);

        // Exécute
        paysService.delete(1L);

        // Vérifie que delete a été appelé
        verify(paysRepository).deleteById(1L);
    }

    @Test
    void delete_WithNonExistingId_ShouldThrowException() {
        // Simule que le pays n'existe pas
        when(paysRepository.existsById(99L)).thenReturn(false);

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> paysService.delete(99L))
            .isInstanceOf(ResourceNotFoundException.class);
    }
}
package sn.uam.olympic_medals.service;

import java.time.LocalDate;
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

import sn.uam.olympic_medals.dto.mapper.AthleteMapper;
import sn.uam.olympic_medals.dto.request.AthleteRequestDTO;
import sn.uam.olympic_medals.dto.response.AthleteResponseDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@ExtendWith(MockitoExtension.class)
class AthleteServiceTest {

    @Mock
    private AthleteRepository athleteRepository;  // Simule le repository

    @Mock
    private PaysRepository paysRepository;        // Simule le repository pays

    @Mock
    private AthleteMapper athleteMapper;          // Simule le mapper

    @InjectMocks
    private AthleteServiceImpl athleteService;    // Injecte les mocks

    private Athlete athlete;                      // Donnée de test
    private Pays pays;                            // Donnée de test
    private AthleteRequestDTO athleteRequestDTO;  // DTO de requête
    private AthleteResponseDTO athleteResponseDTO; // DTO de réponse

    @BeforeEach
    void setUp() {
        // Initialise les données avant chaque test
        pays = new Pays();
        pays.setId(1L);
        pays.setCode("FRA");
        pays.setNom("France");

        athlete = new Athlete();
        athlete.setId(1L);
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);

        athleteRequestDTO = new AthleteRequestDTO();
        athleteRequestDTO.setNom("Doe");
        athleteRequestDTO.setPrenom("John");
        athleteRequestDTO.setDateNaissance(LocalDate.of(2000, 1, 15));
        athleteRequestDTO.setDiscipline("Natation");
        athleteRequestDTO.setPaysId(1L);

        athleteResponseDTO = new AthleteResponseDTO();
        athleteResponseDTO.setId(1L);
        athleteResponseDTO.setNom("Doe");
        athleteResponseDTO.setPrenom("John");
        athleteResponseDTO.setNomComplet("John Doe");
        athleteResponseDTO.setDiscipline("Natation");
        athleteResponseDTO.setPaysId(1L);
        athleteResponseDTO.setPaysNom("France");
    }

    @Test
    void findAll_ShouldReturnListOfAthletes() {
        // Simule la liste des athlètes
        List<Athlete> athletes = Arrays.asList(athlete);
        when(athleteRepository.findAll()).thenReturn(athletes);
        when(athleteMapper.toDto(athlete)).thenReturn(athleteResponseDTO);

        // Exécute
        List<AthleteResponseDTO> result = athleteService.findAll();

        // Vérifie
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNom()).isEqualTo("Doe");
        verify(athleteRepository).findAll();
    }

    @Test
    void findById_WithExistingId_ShouldReturnAthlete() {
        // Simule un athlète trouvé par ID
        when(athleteRepository.findById(1L)).thenReturn(Optional.of(athlete));
        when(athleteMapper.toDto(athlete)).thenReturn(athleteResponseDTO);

        // Exécute
        AthleteResponseDTO result = athleteService.findById(1L);

        // Vérifie
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNom()).isEqualTo("Doe");
        verify(athleteRepository).findById(1L);
    }

    @Test
    void findById_WithNonExistingId_ShouldThrowException() {
        // Simule un athlète non trouvé
        when(athleteRepository.findById(99L)).thenReturn(Optional.empty());

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> athleteService.findById(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Athlète non trouvé");
    }

    @Test
    void findByPaysId_WithExistingPays_ShouldReturnAthletes() {
        // Simule que le pays existe
        when(paysRepository.existsById(1L)).thenReturn(true);
        when(athleteRepository.findByPaysId(1L)).thenReturn(Arrays.asList(athlete));
        when(athleteMapper.toDto(athlete)).thenReturn(athleteResponseDTO);

        // Exécute
        List<AthleteResponseDTO> result = athleteService.findByPaysId(1L);

        // Vérifie
        assertThat(result).hasSize(1);
        verify(paysRepository).existsById(1L);
        verify(athleteRepository).findByPaysId(1L);
    }

    @Test
    void findByPaysId_WithNonExistingPays_ShouldThrowException() {
        // Simule que le pays n'existe pas
        when(paysRepository.existsById(99L)).thenReturn(false);

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> athleteService.findByPaysId(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Pays non trouvé");
    }

    @Test
    void save_ShouldCreateAthlete() {
        // Simule la sauvegarde
        when(paysRepository.findById(1L)).thenReturn(Optional.of(pays));
        when(athleteMapper.toEntity(athleteRequestDTO, pays)).thenReturn(athlete);
        when(athleteRepository.save(athlete)).thenReturn(athlete);
        when(athleteMapper.toDto(athlete)).thenReturn(athleteResponseDTO);

        // Exécute
        AthleteResponseDTO result = athleteService.save(athleteRequestDTO);

        // Vérifie
        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("Doe");
        verify(athleteRepository).save(athlete);
    }

    @Test
    void save_WithNonExistingPays_ShouldThrowException() {
        // Simule que le pays n'existe pas
        when(paysRepository.findById(99L)).thenReturn(Optional.empty());

        // Prépare un DTO avec un pays inexistant
        AthleteRequestDTO dto = new AthleteRequestDTO();
        dto.setPaysId(99L);

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> athleteService.save(dto))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Pays non trouvé");
    }

    @Test
    void update_WithExistingId_ShouldUpdateAthlete() {
        // Simule la mise à jour
        when(athleteRepository.findById(1L)).thenReturn(Optional.of(athlete));
        when(paysRepository.findById(1L)).thenReturn(Optional.of(pays));
        when(athleteRepository.save(athlete)).thenReturn(athlete);
        when(athleteMapper.toDto(athlete)).thenReturn(athleteResponseDTO);

        // Exécute
        AthleteResponseDTO result = athleteService.update(1L, athleteRequestDTO);

        // Vérifie
        assertThat(result).isNotNull();
        verify(athleteRepository).save(athlete);
    }

    @Test
    void delete_WithExistingId_ShouldDeleteAthlete() {
        // Simule la suppression
        when(athleteRepository.existsById(1L)).thenReturn(true);
        doNothing().when(athleteRepository).deleteById(1L);

        // Exécute
        athleteService.delete(1L);

        // Vérifie que delete a été appelé
        verify(athleteRepository).deleteById(1L);
    }

    @Test
    void delete_WithNonExistingId_ShouldThrowException() {
        // Simule un athlète inexistant
        when(athleteRepository.existsById(99L)).thenReturn(false);

        // Vérifie que l'exception est levée
        assertThatThrownBy(() -> athleteService.delete(99L))
            .isInstanceOf(ResourceNotFoundException.class);
    }
}

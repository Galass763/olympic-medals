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
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.uam.olympic_medals.dto.mapper.MedailleMapper;
import sn.uam.olympic_medals.dto.request.MedailleRequestDTO;
import sn.uam.olympic_medals.dto.response.MedailleResponseDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.BadRequestException;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.CompetitionRepository;
import sn.uam.olympic_medals.repository.MedailleRepository;

@ExtendWith(MockitoExtension.class)  // Active Mockito pour les tests unitaires
class MedailleServiceTest {


    // MOCKS (Simulation des dépendances externes)
    @Mock
    private MedailleRepository medailleRepository;      // Simule l'accès aux médailles en DB
    
    @Mock
    private AthleteRepository athleteRepository;        // Simule l'accès aux athlètes en DB
    
    @Mock
    private CompetitionRepository competitionRepository; // Simule l'accès aux compétitions en DB
    
    @Mock
    private MedailleMapper medailleMapper;              // Simule la conversion Entité ↔ DTO
    
    @InjectMocks
    private MedailleServiceImpl medailleService;        // Injecte les mocks dans le service

    
    // DONNÉES DE TEST

    
    private Medaille medaille;           // Entité Médaille
    private Athlete athlete;             // Entité Athlète (dépendance)
    private Competition competition;     // Entité Compétition (dépendance)
    private Pays pays;                   // Entité Pays (lié à l'athlète)
    private MedailleRequestDTO requestDTO;   // DTO pour la création
    private MedailleResponseDTO responseDTO; // DTO pour la réponse

    // Exécuté avant chaque test pour initialiser les données
    @BeforeEach
    void setUp() {
        // Création d'un pays de test
        pays = new Pays();
        pays.setId(1L);
        pays.setCode("FRA");
        pays.setNom("France");

        // Création d'un athlète de test (lié à la France)
        athlete = new Athlete();
        athlete.setId(1L);
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setPays(pays);

        // Création d'une compétition de test
        competition = new Competition();
        competition.setId(1L);
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");

        // Création d'une médaille d'or
        medaille = new Medaille();
        medaille.setId(1L);
        medaille.setType(Medaille.Type.OR);
        medaille.setDateObtention(LocalDate.of(2026, 7, 28));
        medaille.setAthlete(athlete);
        medaille.setPays(pays);
        medaille.setCompetition(competition);

        // DTO pour la création (sans ID)
        requestDTO = new MedailleRequestDTO();
        requestDTO.setType("OR");
        requestDTO.setDateObtention(LocalDate.of(2026, 7, 28));
        requestDTO.setAthleteId(1L);
        requestDTO.setCompetitionId(1L);

        // DTO pour la réponse (avec détails complets)
        responseDTO = new MedailleResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setType("OR");
        responseDTO.setDateObtention(LocalDate.of(2026, 7, 28));
        responseDTO.setAthleteId(1L);
        responseDTO.setAthleteNom("Doe");
        responseDTO.setAthletePrenom("John");
        responseDTO.setAthleteNomComplet("John Doe");
        responseDTO.setPaysId(1L);
        responseDTO.setPaysNom("France");
        responseDTO.setPaysCode("FRA");
        responseDTO.setCompetitionId(1L);
        responseDTO.setCompetitionNom("100m Nage Libre");
    }

    
    // TEST 1: Récupérer TOUTES les médailles
    
    @Test
    void findAll_ShouldReturnListOfMedailles() {
        // GIVEN - Simule une liste d'une médaille
        List<Medaille> medailles = Arrays.asList(medaille);
        when(medailleRepository.findAll()).thenReturn(medailles);
        when(medailleMapper.toDto(medaille)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode findAll
        List<MedailleResponseDTO> result = medailleService.findAll();

        // THEN - Vérifications
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getType()).isEqualTo("OR");
        assertThat(result.get(0).getAthleteNom()).isEqualTo("Doe");
        
        verify(medailleRepository).findAll();
    }

    
    // TEST 2: Récupérer une médaille par ID (EXISTANT)

    @Test
    void findById_WithExistingId_ShouldReturnMedaille() {
        // GIVEN - Simule qu'une médaille existe avec l'ID 1
        when(medailleRepository.findById(1L)).thenReturn(Optional.of(medaille));
        when(medailleMapper.toDto(medaille)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode findById
        MedailleResponseDTO result = medailleService.findById(1L);

        // THEN - Vérifications
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getType()).isEqualTo("OR");
        
        verify(medailleRepository).findById(1L);
    }

    
    // TEST 3: Récupérer une médaille par ID (INEXISTANT)
    
    @Test
    void findById_WithNonExistingId_ShouldThrowException() {
        // GIVEN - Simule qu'aucune médaille n'existe avec l'ID 99
        when(medailleRepository.findById(99L)).thenReturn(Optional.empty());

        // WHEN & THEN - Vérifie que l'exception est levée
        assertThatThrownBy(() -> medailleService.findById(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Médaille non trouvée");
    }

    // ==========================================
    // TEST 4: Récupérer les médailles d'un ATHLÈTE (existant)
    // ==========================================
    @Test
    void findByAthleteId_WithExistingAthlete_ShouldReturnMedailles() {
        // GIVEN - Simule qu'un athlète existe avec l'ID 1
        when(athleteRepository.existsById(1L)).thenReturn(true);
        when(medailleRepository.findByAthleteId(1L)).thenReturn(Arrays.asList(medaille));
        when(medailleMapper.toDto(medaille)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode findByAthleteId
        List<MedailleResponseDTO> result = medailleService.findByAthleteId(1L);

        // THEN - Vérifications
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAthleteId()).isEqualTo(1L);
        
        verify(athleteRepository).existsById(1L);
        verify(medailleRepository).findByAthleteId(1L);
    }

    // ==========================================
    // TEST 5: Récupérer les médailles d'une COMPÉTITION (existante)
    // ==========================================
    @Test
    void findByCompetitionId_WithExistingCompetition_ShouldReturnMedailles() {
        // GIVEN - Simule qu'une compétition existe avec l'ID 1
        when(competitionRepository.existsById(1L)).thenReturn(true);
        when(medailleRepository.findByCompetitionId(1L)).thenReturn(Arrays.asList(medaille));
        when(medailleMapper.toDto(medaille)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode findByCompetitionId
        List<MedailleResponseDTO> result = medailleService.findByCompetitionId(1L);

        // THEN - Vérifications
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCompetitionId()).isEqualTo(1L);
        
        verify(competitionRepository).existsById(1L);
        verify(medailleRepository).findByCompetitionId(1L);
    }

    // ==========================================
    // TEST 6: Créer une médaille (CAS NORMAL)
    // ==========================================
    @Test
    void save_ShouldCreateMedaille() {
        // GIVEN - Simule que l'athlète existe
        when(athleteRepository.findById(1L)).thenReturn(Optional.of(athlete));
        // GIVEN - Simule que la compétition existe
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        // GIVEN - Simule que l'athlète n'a PAS encore de médaille dans cette compétition
        when(medailleRepository.existsByAthleteIdAndCompetitionId(1L, 1L)).thenReturn(false);
        // GIVEN - Simule la conversion et la sauvegarde
        when(medailleMapper.toEntity(requestDTO, athlete, pays, competition)).thenReturn(medaille);
        when(medailleRepository.save(medaille)).thenReturn(medaille);
        when(medailleMapper.toDto(medaille)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode save
        MedailleResponseDTO result = medailleService.save(requestDTO);

        // THEN - Vérifications
        assertThat(result).isNotNull();
        assertThat(result.getType()).isEqualTo("OR");
        assertThat(result.getAthleteNom()).isEqualTo("Doe");
        
        // Vérifie que les appels ont bien eu lieu
        verify(athleteRepository).findById(1L);
        verify(competitionRepository).findById(1L);
        verify(medailleRepository).existsByAthleteIdAndCompetitionId(1L, 1L);
        verify(medailleRepository).save(medaille);
    }

    // ==========================================
    // TEST 7: Créer une médaille (ATHLÈTE INEXISTANT)
    // Doit lever une exception ResourceNotFoundException
    // ==========================================
    @Test
    void save_WithNonExistingAthlete_ShouldThrowException() {
        // GIVEN - Simule qu'aucun athlète n'existe avec l'ID 99
        when(athleteRepository.findById(99L)).thenReturn(Optional.empty());

        // Crée un DTO avec un athlète inexistant
        MedailleRequestDTO invalidDTO = new MedailleRequestDTO();
        invalidDTO.setAthleteId(99L);
        invalidDTO.setCompetitionId(1L);
        invalidDTO.setType("OR");

        // WHEN & THEN - Vérifie que l'exception est levée
        assertThatThrownBy(() -> medailleService.save(invalidDTO))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Athlète non trouvé");
        
        // Vérifie que save n'a PAS été appelé
        verify(medailleRepository, never()).save(any());
    }

    // ==========================================
    // TEST 8: Créer une médaille (COMPÉTITION INEXISTANTE)
    // ==========================================
    @Test
    void save_WithNonExistingCompetition_ShouldThrowException() {
        // GIVEN - Simule que l'athlète existe
        when(athleteRepository.findById(1L)).thenReturn(Optional.of(athlete));
        // GIVEN - Simule qu'aucune compétition n'existe avec l'ID 99
        when(competitionRepository.findById(99L)).thenReturn(Optional.empty());

        // Crée un DTO avec une compétition inexistante
        MedailleRequestDTO invalidDTO = new MedailleRequestDTO();
        invalidDTO.setAthleteId(1L);
        invalidDTO.setCompetitionId(99L);
        invalidDTO.setType("OR");

        // WHEN & THEN - Vérifie que l'exception est levée
        assertThatThrownBy(() -> medailleService.save(invalidDTO))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Compétition non trouvée");
        
        // Vérifie que save n'a PAS été appelé
        verify(medailleRepository, never()).save(any());
    }

    // ==========================================
    // TEST 9: Créer une médaille (DOUBLON - même athlète, même compétition)
    // Doit lever une exception BadRequestException
    // ==========================================
    @Test
    void save_WithDuplicateMedal_ShouldThrowException() {
        // GIVEN - Simule que l'athlète existe
        when(athleteRepository.findById(1L)).thenReturn(Optional.of(athlete));
        // GIVEN - Simule que la compétition existe
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        // GIVEN - Simule que l'athlète a DÉJÀ une médaille dans cette compétition
        when(medailleRepository.existsByAthleteIdAndCompetitionId(1L, 1L)).thenReturn(true);

        // WHEN & THEN - Vérifie que l'exception BadRequestException est levée
        assertThatThrownBy(() -> medailleService.save(requestDTO))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("a déjà une médaille");
        
        // Vérifie que save n'a PAS été appelé
        verify(medailleRepository, never()).save(any());
    }
}
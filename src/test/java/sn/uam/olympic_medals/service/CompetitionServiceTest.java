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
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import sn.uam.olympic_medals.dto.mapper.CompetitionMapper;
import sn.uam.olympic_medals.dto.request.CompetitionRequestDTO;
import sn.uam.olympic_medals.dto.response.CompetitionResponseDTO;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.exception.BadRequestException;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.CompetitionRepository;

@ExtendWith(MockitoExtension.class)  // Active Mockito pour les tests unitaires
class CompetitionServiceTest {

    // ==========================================
    // MOCKS (Simulation des dépendances externes)
    // ==========================================
    
    @Mock
    private CompetitionRepository competitionRepository;  // Simule l'accès aux compétitions en DB
    
    @Mock
    private CompetitionMapper competitionMapper;          // Simule la conversion Entité ↔ DTO
    
    @InjectMocks
    private CompetitionServiceImpl competitionService;    // Injecte les mocks dans le service à tester

    // ==========================================
    // DONNÉES DE TEST
    // ==========================================
    
    private Competition competition;           // Entité Competition pour les tests
    private CompetitionRequestDTO requestDTO;   // DTO de requête (POST/PUT)
    private CompetitionResponseDTO responseDTO; // DTO de réponse (GET)

    // Exécuté avant chaque test pour initialiser les données
    @BeforeEach
    void setUp() {
        // Création d'une compétition de test
        competition = new Competition();
        competition.setId(1L);
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        competition.setStatut(Competition.Statut.PLANIFIEE);

        // DTO pour la création/modification (sans ID)
        requestDTO = new CompetitionRequestDTO();
        requestDTO.setNom("100m Nage Libre");
        requestDTO.setDiscipline("Natation");
        requestDTO.setDateDebut(LocalDate.of(2026, 7, 28));
        requestDTO.setDateFin(LocalDate.of(2026, 7, 29));

        // DTO pour la réponse (avec ID)
        responseDTO = new CompetitionResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNom("100m Nage Libre");
        responseDTO.setDiscipline("Natation");
        responseDTO.setDateDebut(LocalDate.of(2026, 7, 28));
        responseDTO.setDateFin(LocalDate.of(2026, 7, 29));
        responseDTO.setStatut("PLANIFIEE");
    }

    // ==========================================
    // TEST 1: Récupérer TOUTES les compétitions
    // ==========================================
    @Test
    void findAll_ShouldReturnListOfCompetitions() {
        // GIVEN - Préparation : Simule une liste d'une compétition
        List<Competition> competitions = Arrays.asList(competition);
        when(competitionRepository.findAll()).thenReturn(competitions);
        when(competitionMapper.toDto(competition)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode findAll du service
        List<CompetitionResponseDTO> result = competitionService.findAll();

        // THEN - Vérifications
        assertThat(result).hasSize(1);                    // La liste contient 1 élément
        assertThat(result.get(0).getNom()).isEqualTo("100m Nage Libre");
        assertThat(result.get(0).getDiscipline()).isEqualTo("Natation");
        
        // Vérifie que le repository a bien été appelé une fois
        verify(competitionRepository).findAll();
        // Vérifie que le mapper a bien été appelé une fois
        verify(competitionMapper).toDto(competition);
    }

    // ==========================================
    // TEST 2: Récupérer une compétition par ID (EXISTANT)
    // ==========================================
    @Test
    void findById_WithExistingId_ShouldReturnCompetition() {
        // GIVEN - Simule qu'une compétition existe avec l'ID 1
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(competitionMapper.toDto(competition)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode findById
        CompetitionResponseDTO result = competitionService.findById(1L);

        // THEN - Vérifications
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNom()).isEqualTo("100m Nage Libre");
        
        // Vérifie que le repository a bien été appelé avec l'ID 1
        verify(competitionRepository).findById(1L);
    }

    // ==========================================
    // TEST 3: Récupérer une compétition par ID (INEXISTANT)
    // Doit lever une exception ResourceNotFoundException
    // ==========================================
    @Test
    void findById_WithNonExistingId_ShouldThrowException() {
        // GIVEN - Simule qu'aucune compétition n'existe avec l'ID 99
        when(competitionRepository.findById(99L)).thenReturn(Optional.empty());

        // WHEN & THEN - Vérifie que l'exception est levée
        assertThatThrownBy(() -> competitionService.findById(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Compétition non trouvée");
    }

    // ==========================================
    // TEST 4: Créer une nouvelle compétition (DATES VALIDES)
    // ==========================================
    @Test
    void save_ShouldCreateCompetition() {
        // GIVEN - Simule la conversion et la sauvegarde
        when(competitionMapper.toEntity(requestDTO)).thenReturn(competition);
        when(competitionRepository.save(competition)).thenReturn(competition);
        when(competitionMapper.toDto(competition)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode save
        CompetitionResponseDTO result = competitionService.save(requestDTO);

        // THEN - Vérifications
        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("100m Nage Libre");
        assertThat(result.getStatut()).isEqualTo("PLANIFIEE");
        
        // Vérifie que save a bien été appelé une fois
        verify(competitionRepository).save(competition);
    }

    // ==========================================
    // TEST 5: Créer une compétition avec DATES INVALIDE (fin < début)
    // Doit lever une exception BadRequestException
    // ==========================================
    @Test
    void save_WithInvalidDates_ShouldThrowException() {
        // GIVEN - Crée un DTO avec date de fin avant date de début
        CompetitionRequestDTO invalidDTO = new CompetitionRequestDTO();
        invalidDTO.setNom("Compétition invalide");
        invalidDTO.setDiscipline("Test");
        invalidDTO.setDateDebut(LocalDate.of(2026, 7, 29));  // 29 juillet
        invalidDTO.setDateFin(LocalDate.of(2026, 7, 28));    // 28 juillet (AVANT début)

        // WHEN & THEN - Vérifie que l'exception BadRequestException est levée
        assertThatThrownBy(() -> competitionService.save(invalidDTO))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("La date de fin doit être après la date de début");
        
        // Vérifie que save n'a PAS été appelé (car validation échouée)
        verify(competitionRepository, never()).save(any());
    }

    // ==========================================
    // TEST 6: Modifier une compétition EXISTANTE
    // ==========================================
    @Test
    void update_WithExistingId_ShouldUpdateCompetition() {
        // GIVEN - Simule qu'une compétition existe avec l'ID 1
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(competitionRepository.save(competition)).thenReturn(competition);
        when(competitionMapper.toDto(competition)).thenReturn(responseDTO);

        // WHEN - Exécute la méthode update
        CompetitionResponseDTO result = competitionService.update(1L, requestDTO);

        // THEN - Vérifications
        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("100m Nage Libre");
        
        // Vérifie que findById et save ont été appelés
        verify(competitionRepository).findById(1L);
        verify(competitionRepository).save(competition);
    }

    // ==========================================
    // TEST 7: Supprimer une compétition EXISTANTE
    // ==========================================
    @Test
    void delete_WithExistingId_ShouldDeleteCompetition() {
        // GIVEN - Simule qu'une compétition existe avec l'ID 1
        when(competitionRepository.existsById(1L)).thenReturn(true);
        doNothing().when(competitionRepository).deleteById(1L);

        // WHEN - Exécute la méthode delete
        competitionService.delete(1L);

        // THEN - Vérifie que deleteById a bien été appelé une fois
        verify(competitionRepository).deleteById(1L);
    }

    // ==========================================
    // TEST 8: Supprimer une compétition INEXISTANTE
    // Doit lever une exception ResourceNotFoundException
    // ==========================================
    @Test
    void delete_WithNonExistingId_ShouldThrowException() {
        // GIVEN - Simule qu'aucune compétition n'existe avec l'ID 99
        when(competitionRepository.existsById(99L)).thenReturn(false);

        // WHEN & THEN - Vérifie que l'exception est levée
        assertThatThrownBy(() -> competitionService.delete(99L))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Compétition non trouvée");
        
        // Vérifie que deleteById n'a PAS été appelé
        verify(competitionRepository, never()).deleteById(anyLong());
    }
}
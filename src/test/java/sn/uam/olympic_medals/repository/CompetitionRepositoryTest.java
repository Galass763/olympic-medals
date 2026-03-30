package sn.uam.olympic_medals.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import sn.uam.olympic_medals.entity.Competition;

@DataJpaTest                     // Test JPA avec base H2
@ActiveProfiles("test")          // Utilise la config de test
class CompetitionRepositoryTest {

    @Autowired
    private CompetitionRepository competitionRepository;

    private Competition competition;

    @BeforeEach
    void setUp() {
        competition = new Competition();
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        competition.setStatut(Competition.Statut.PLANIFIEE);
    }

    // Test 1: Sauvegarde d'une compétition
    @Test
    void save_ShouldPersistCompetition() {
        Competition saved = competitionRepository.save(competition);
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getNom()).isEqualTo("100m Nage Libre");
    }

    // Test 2: Recherche par discipline
    @Test
    void findByDiscipline_ShouldReturnCompetitions() {
        competitionRepository.save(competition);
        List<Competition> competitions = competitionRepository.findByDiscipline("Natation");
        assertThat(competitions).hasSize(1);
        assertThat(competitions.get(0).getDiscipline()).isEqualTo("Natation");
    }

    // Test 3: Recherche par statut
    @Test
    void findByStatut_ShouldReturnCompetitions() {
        competitionRepository.save(competition);
        List<Competition> competitions = competitionRepository.findByStatut(Competition.Statut.PLANIFIEE);
        assertThat(competitions).hasSize(1);
        assertThat(competitions.get(0).getStatut()).isEqualTo(Competition.Statut.PLANIFIEE);
    }

    // Test 4: Recherche par ID existant
    @Test
    void findById_WithExistingId_ShouldReturnCompetition() {
        Competition saved = competitionRepository.save(competition);
        Optional<Competition> found = competitionRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getNom()).isEqualTo("100m Nage Libre");
    }

    // Test 5: Suppression
    @Test
    void delete_ShouldRemoveCompetition() {
        Competition saved = competitionRepository.save(competition);
        competitionRepository.deleteById(saved.getId());
        Optional<Competition> found = competitionRepository.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}
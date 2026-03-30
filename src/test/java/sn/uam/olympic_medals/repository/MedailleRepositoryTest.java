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

import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;

@DataJpaTest
@ActiveProfiles("test")
class MedailleRepositoryTest {

    @Autowired
    private MedailleRepository medailleRepository;

    @Autowired
    private AthleteRepository athleteRepository;

    @Autowired
    private CompetitionRepository competitionRepository;

    @Autowired
    private PaysRepository paysRepository;

    private Medaille medaille;
    private Athlete athlete;
    private Competition competition;
    private Pays pays;

    @BeforeEach
    void setUp() {
        // Nettoyage
        medailleRepository.deleteAll();
        athleteRepository.deleteAll();
        competitionRepository.deleteAll();
        paysRepository.deleteAll();
        
        // Création d'un pays
        pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        pays = paysRepository.save(pays);

        // Création d'un athlète
        athlete = new Athlete();
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);
        athlete = athleteRepository.save(athlete);

        // Création d'une compétition
        competition = new Competition();
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        competition = competitionRepository.save(competition);

        // Création d'une médaille
        medaille = new Medaille();
        medaille.setType(Medaille.Type.OR);
        medaille.setDateObtention(LocalDate.of(2026, 7, 28));
        medaille.setAthlete(athlete);
        medaille.setPays(pays);
        medaille.setCompetition(competition);
    }

    // Test 1: Sauvegarde d'une médaille
    @Test
    void save_ShouldPersistMedaille() {
        Medaille saved = medailleRepository.save(medaille);
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getType()).isEqualTo(Medaille.Type.OR);
    }

    // Test 2: Recherche par athlète
    @Test
    void findByAthleteId_ShouldReturnMedailles() {
        medailleRepository.save(medaille);
        List<Medaille> medailles = medailleRepository.findByAthleteId(athlete.getId());
        assertThat(medailles).hasSize(1);
        assertThat(medailles.get(0).getAthlete().getId()).isEqualTo(athlete.getId());
    }

    // Test 3: Recherche par compétition
    @Test
    void findByCompetitionId_ShouldReturnMedailles() {
        medailleRepository.save(medaille);
        List<Medaille> medailles = medailleRepository.findByCompetitionId(competition.getId());
        assertThat(medailles).hasSize(1);
        assertThat(medailles.get(0).getCompetition().getId()).isEqualTo(competition.getId());
    }

    // Test 4: Recherche par pays
    @Test
    void findByPaysId_ShouldReturnMedailles() {
        medailleRepository.save(medaille);
        List<Medaille> medailles = medailleRepository.findByPaysId(pays.getId());
        assertThat(medailles).hasSize(1);
        assertThat(medailles.get(0).getPays().getId()).isEqualTo(pays.getId());
    }

    // Test 5: Vérifier existence doublon
    @Test
    void existsByAthleteIdAndCompetitionId_ShouldReturnTrue() {
        medailleRepository.save(medaille);
        boolean exists = medailleRepository.existsByAthleteIdAndCompetitionId(athlete.getId(), competition.getId());
        assertThat(exists).isTrue();
    }

    // Test 6: Suppression
    @Test
    void delete_ShouldRemoveMedaille() {
        Medaille saved = medailleRepository.save(medaille);
        medailleRepository.deleteById(saved.getId());
        Optional<Medaille> found = medailleRepository.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}

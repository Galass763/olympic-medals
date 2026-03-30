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
import sn.uam.olympic_medals.entity.Pays;

@DataJpaTest
@ActiveProfiles("test")
class AthleteRepositoryTest {

    @Autowired
    private AthleteRepository athleteRepository;

    @Autowired
    private PaysRepository paysRepository;

    private Pays pays;
    private Athlete athlete;

    @BeforeEach
    void setUp() {
        // Nettoie
        athleteRepository.deleteAll();
        paysRepository.deleteAll();
        
        // Crée un pays
        pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        pays = paysRepository.save(pays);

        // Crée un athlète
        athlete = new Athlete();
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);
    }

    @Test
    void save_ShouldPersistAthlete() {
        Athlete saved = athleteRepository.save(athlete);

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getNom()).isEqualTo("Doe");
    }

    @Test
    void findByPaysId_ShouldReturnAthletes() {
        athleteRepository.save(athlete);

        List<Athlete> athletes = athleteRepository.findByPaysId(pays.getId());

        assertThat(athletes).hasSize(1);
        assertThat(athletes.get(0).getNom()).isEqualTo("Doe");
    }

    @Test
    void findByDiscipline_ShouldReturnAthletes() {
        athleteRepository.save(athlete);

        List<Athlete> athletes = athleteRepository.findByDiscipline("Natation");

        assertThat(athletes).hasSize(1);
        assertThat(athletes.get(0).getDiscipline()).isEqualTo("Natation");
    }

    @Test
    void findById_WithExistingId_ShouldReturnAthlete() {
        Athlete saved = athleteRepository.save(athlete);

        Optional<Athlete> found = athleteRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getNom()).isEqualTo("Doe");
    }

    @Test
    void delete_ShouldRemoveAthlete() {
        Athlete saved = athleteRepository.save(athlete);
        
        athleteRepository.deleteById(saved.getId());
        
        Optional<Athlete> found = athleteRepository.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}

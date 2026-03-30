package sn.uam.olympic_medals.controller;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.transaction.annotation.Transactional;

import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.CompetitionRepository;
import sn.uam.olympic_medals.repository.MedailleRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
class ClassementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PaysRepository paysRepository;

    @Autowired
    private AthleteRepository athleteRepository;

    @Autowired
    private CompetitionRepository competitionRepository;

    @Autowired
    private MedailleRepository medailleRepository;

    private Pays pays;
    private Athlete athlete;
    private Competition competition;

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

        // Création d'une médaille d'or
        Medaille medaille = new Medaille();
        medaille.setType(Medaille.Type.OR);
        medaille.setDateObtention(LocalDate.of(2026, 7, 28));
        medaille.setAthlete(athlete);
        medaille.setPays(pays);
        medaille.setCompetition(competition);
        medailleRepository.save(medaille);
    }

    // Test 1: Classement général → 200 OK
    @Test
    void getClassementGeneral_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/classement"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].paysNom").value("France"))
                .andExpect(jsonPath("$[0].medaillesOr").value(1));
    }

    // Test 2: Classement trié par or → 200 OK
    @Test
    void getClassementByGold_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/classement?tri=or"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].medaillesOr").value(1));
    }

    // Test 3: Classement trié par points → 200 OK
    @Test
    void getClassementByPoints_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/classement?tri=points"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].points").value(3));
    }

    // Test 4: Statistiques d'un pays existant → 200 OK
    @Test
    void getStatsPays_WithExistingId_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/classement/pays/{paysId}", pays.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paysNom").value("France"))
                .andExpect(jsonPath("$.medaillesOr").value(1))
                .andExpect(jsonPath("$.points").value(3));
    }

    // Test 5: Statistiques d'un pays inexistant → 404 Not Found
    @Test
    void getStatsPays_WithNonExistingId_ShouldReturn404() throws Exception {
        mockMvc.perform(get("/api/v1/classement/pays/999"))
                .andExpect(status().isNotFound());
    }
}
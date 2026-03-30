package sn.uam.olympic_medals.controller;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;

import sn.uam.olympic_medals.dto.request.MedailleRequestDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.CompetitionRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
class MedailleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PaysRepository paysRepository;

    @Autowired
    private AthleteRepository athleteRepository;

    @Autowired
    private CompetitionRepository competitionRepository;

    private MedailleRequestDTO medailleRequestDTO;
    private Athlete athlete;
    private Competition competition;
    private Pays pays;

    @BeforeEach
    void setUp() {
        // Nettoyage
        paysRepository.deleteAll();
        athleteRepository.deleteAll();
        competitionRepository.deleteAll();
        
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

        // DTO pour la médaille
        medailleRequestDTO = new MedailleRequestDTO();
        medailleRequestDTO.setType("OR");
        medailleRequestDTO.setDateObtention(LocalDate.of(2026, 7, 28));
        medailleRequestDTO.setAthleteId(athlete.getId());
        medailleRequestDTO.setCompetitionId(competition.getId());
    }

    // Test 1: Création d'une médaille → 201 Created
    @Test
    void createMedaille_ShouldReturn201() throws Exception {
        mockMvc.perform(post("/api/v1/medailles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(medailleRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.type").value("OR"));
    }

    // Test 2: Création avec athlète inexistant → 404 Not Found
    @Test
    void createMedaille_WithNonExistingAthlete_ShouldReturn404() throws Exception {
        medailleRequestDTO.setAthleteId(999L);

        mockMvc.perform(post("/api/v1/medailles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(medailleRequestDTO)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value(containsString("Athlète")));
    }

    // Test 3: Création avec compétition inexistante → 404 Not Found
    @Test
    void createMedaille_WithNonExistingCompetition_ShouldReturn404() throws Exception {
        medailleRequestDTO.setCompetitionId(999L);

        mockMvc.perform(post("/api/v1/medailles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(medailleRequestDTO)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value(containsString("Compétition")));
    }

    // Test 4: Liste toutes les médailles → 200 OK
    @Test
    void getAllMedailles_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/medailles"))
                .andExpect(status().isOk());
    }

    // Test 5: Recherche par ID existant → 200 OK
    @Test
    void getMedailleById_WithExistingId_ShouldReturn200() throws Exception {
        String response = mockMvc.perform(post("/api/v1/medailles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(medailleRequestDTO)))
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/api/v1/medailles/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
    }

    // Test 6: Recherche par ID inexistant → 404 Not Found
    @Test
    void getMedailleById_WithNonExistingId_ShouldReturn404() throws Exception {
        mockMvc.perform(get("/api/v1/medailles/999"))
                .andExpect(status().isNotFound());
    }

    // Test 7: Médailles d'un athlète → 200 OK
    @Test
    void getMedaillesByAthleteId_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/medailles/athlete/{athleteId}", athlete.getId()))
                .andExpect(status().isOk());
    }

    // Test 8: Médailles d'une compétition → 200 OK
    @Test
    void getMedaillesByCompetitionId_ShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/medailles/competition/{competitionId}", competition.getId()))
                .andExpect(status().isOk());
    }
}
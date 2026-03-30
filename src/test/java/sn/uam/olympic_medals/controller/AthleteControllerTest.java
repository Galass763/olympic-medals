package sn.uam.olympic_medals.controller;

import java.time.LocalDate;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;

import sn.uam.olympic_medals.dto.request.AthleteRequestDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
class AthleteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PaysRepository paysRepository;

    @Autowired
    private AthleteRepository athleteRepository;

    private AthleteRequestDTO athleteRequestDTO;
    private Pays pays;

    @BeforeEach
    void setUp() {
        // Nettoie les données
        athleteRepository.deleteAll();
        paysRepository.deleteAll();
        
        // Crée un pays
        pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        pays = paysRepository.save(pays);

        // Prépare le DTO
        athleteRequestDTO = new AthleteRequestDTO();
        athleteRequestDTO.setNom("Doe");
        athleteRequestDTO.setPrenom("John");
        athleteRequestDTO.setDateNaissance(LocalDate.of(2000, 1, 15));
        athleteRequestDTO.setDiscipline("Natation");
        athleteRequestDTO.setPaysId(pays.getId());
    }

    @Test
    void createAthlete_ShouldReturn201() throws Exception {
        mockMvc.perform(post("/api/v1/athletes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(athleteRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nom").value("Doe"))
                .andExpect(jsonPath("$.prenom").value("John"));
    }

    @Test
    void getAllAthletes_ShouldReturn200() throws Exception {
        // Ajoute un athlète
        Athlete athlete = new Athlete();
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);
        athleteRepository.save(athlete);

        mockMvc.perform(get("/api/v1/athletes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[0].nom").value("Doe"));
    }

    @Test
    void getAthleteById_WithExistingId_ShouldReturn200() throws Exception {
        // Ajoute un athlète
        Athlete athlete = new Athlete();
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);
        Athlete savedAthlete = athleteRepository.save(athlete);

        mockMvc.perform(get("/api/v1/athletes/{id}", savedAthlete.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedAthlete.getId()))
                .andExpect(jsonPath("$.nom").value("Doe"));
    }

    @Test
    void getAthleteById_WithNonExistingId_ShouldReturn404() throws Exception {
        mockMvc.perform(get("/api/v1/athletes/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAthletesByPaysId_ShouldReturn200() throws Exception {
        // Ajoute un athlète
        Athlete athlete = new Athlete();
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);
        athleteRepository.save(athlete);

        mockMvc.perform(get("/api/v1/athletes/pays/{paysId}", pays.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    void deleteAthlete_WithExistingId_ShouldReturn204() throws Exception {
        // Ajoute un athlète
        Athlete athlete = new Athlete();
        athlete.setNom("Doe");
        athlete.setPrenom("John");
        athlete.setDateNaissance(LocalDate.of(2000, 1, 15));
        athlete.setDiscipline("Natation");
        athlete.setPays(pays);
        Athlete savedAthlete = athleteRepository.save(athlete);

        mockMvc.perform(delete("/api/v1/athletes/{id}", savedAthlete.getId()))
                .andExpect(status().isNoContent());
    }
}
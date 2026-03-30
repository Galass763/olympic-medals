package sn.uam.olympic_medals.controller;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;

import sn.uam.olympic_medals.dto.request.CompetitionRequestDTO;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.repository.CompetitionRepository;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
class CompetitionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CompetitionRepository competitionRepository;

    private CompetitionRequestDTO competitionRequestDTO;

    @BeforeEach
    void setUp() {
        competitionRepository.deleteAll();
        
        competitionRequestDTO = new CompetitionRequestDTO();
        competitionRequestDTO.setNom("100m Nage Libre");
        competitionRequestDTO.setDiscipline("Natation");
        competitionRequestDTO.setDateDebut(LocalDate.of(2026, 7, 28));
        competitionRequestDTO.setDateFin(LocalDate.of(2026, 7, 29));
    }

    // Test 1: Création d'une compétition → 201 Created
    @Test
    void createCompetition_ShouldReturn201() throws Exception {
        mockMvc.perform(post("/api/v1/competitions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(competitionRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nom").value("100m Nage Libre"));
    }

    // Test 2: Création avec dates invalides → 400 Bad Request
    @Test
    void createCompetition_WithInvalidDates_ShouldReturn400() throws Exception {
        competitionRequestDTO.setDateDebut(LocalDate.of(2026, 7, 29));
        competitionRequestDTO.setDateFin(LocalDate.of(2026, 7, 28));

        mockMvc.perform(post("/api/v1/competitions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(competitionRequestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(containsString("date")));
    }

    // Test 3: Liste toutes les compétitions → 200 OK
    @Test
    void getAllCompetitions_ShouldReturn200() throws Exception {
        Competition competition = new Competition();
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        competitionRepository.save(competition);

        mockMvc.perform(get("/api/v1/competitions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    // Test 4: Recherche par ID existant → 200 OK
    @Test
    void getCompetitionById_WithExistingId_ShouldReturn200() throws Exception {
        Competition competition = new Competition();
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        Competition saved = competitionRepository.save(competition);

        mockMvc.perform(get("/api/v1/competitions/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()));
    }

    // Test 5: Recherche par ID inexistant → 404 Not Found
    @Test
    void getCompetitionById_WithNonExistingId_ShouldReturn404() throws Exception {
        mockMvc.perform(get("/api/v1/competitions/999"))
                .andExpect(status().isNotFound());
    }

    // Test 6: Modification → 200 OK
    @Test
    void updateCompetition_WithExistingId_ShouldReturn200() throws Exception {
        Competition competition = new Competition();
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        Competition saved = competitionRepository.save(competition);

        CompetitionRequestDTO updateDTO = new CompetitionRequestDTO();
        updateDTO.setNom("100m Nage Libre - Finale");
        updateDTO.setDiscipline("Natation");
        updateDTO.setDateDebut(LocalDate.of(2026, 7, 28));
        updateDTO.setDateFin(LocalDate.of(2026, 7, 29));

        mockMvc.perform(put("/api/v1/competitions/{id}", saved.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("100m Nage Libre - Finale"));
    }

    // Test 7: Suppression → 204 No Content
    @Test
    void deleteCompetition_WithExistingId_ShouldReturn204() throws Exception {
        Competition competition = new Competition();
        competition.setNom("100m Nage Libre");
        competition.setDiscipline("Natation");
        competition.setDateDebut(LocalDate.of(2026, 7, 28));
        competition.setDateFin(LocalDate.of(2026, 7, 29));
        Competition saved = competitionRepository.save(competition);

        mockMvc.perform(delete("/api/v1/competitions/{id}", saved.getId()))
                .andExpect(status().isNoContent());
    }
}
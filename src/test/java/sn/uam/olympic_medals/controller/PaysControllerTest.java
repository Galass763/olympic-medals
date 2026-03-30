package sn.uam.olympic_medals.controller;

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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;

import sn.uam.olympic_medals.dto.request.PaysRequestDTO;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.repository.PaysRepository;

@SpringBootTest                      // Charge toute l'application
@AutoConfigureMockMvc                // Configure MockMvc pour les requêtes HTTP
@Transactional                       // Annule les modifications après test
@ActiveProfiles("test")              // Utilise la config de test
class PaysControllerTest {

    @Autowired
    private MockMvc mockMvc;          // Simule les requêtes HTTP

    @Autowired
    private ObjectMapper objectMapper; // Convertit JSON ↔ Objet

    @Autowired
    private PaysRepository paysRepository; // Accès à la base H2

    private PaysRequestDTO paysRequestDTO;

    @BeforeEach
    void setUp() {
        // Nettoie la base avant chaque test
        paysRepository.deleteAll();
        
        // Prépare les données
        paysRequestDTO = new PaysRequestDTO();
        paysRequestDTO.setCode("FRA");
        paysRequestDTO.setNom("France");
    }

    @Test
    void createPays_ShouldReturn201() throws Exception {
        // Teste la création d'un pays
        mockMvc.perform(post("/api/v1/pays")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(paysRequestDTO)))
                .andExpect(status().isCreated())          // Vérifie code 201
                .andExpect(jsonPath("$.id").exists())     // Vérifie ID présent
                .andExpect(jsonPath("$.code").value("FRA"));
    }

    @Test
    void createPays_WithDuplicateCode_ShouldReturn409() throws Exception {
        // Ajoute un pays en base
        Pays pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        paysRepository.save(pays);

        // Tente de créer un pays avec le même code
        mockMvc.perform(post("/api/v1/pays")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(paysRequestDTO)))
                .andExpect(status().isConflict())        // Vérifie code 409
                .andExpect(jsonPath("$.message").value(containsString("existe déjà")));
    }

    @Test
    void getAllPays_ShouldReturn200() throws Exception {
        // Ajoute un pays
        Pays pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        paysRepository.save(pays);

        // Teste la récupération de tous les pays
        mockMvc.perform(get("/api/v1/pays"))
                .andExpect(status().isOk())               // Vérifie code 200
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[0].code").value("FRA"));
    }

    @Test
    void getPaysById_WithExistingId_ShouldReturn200() throws Exception {
        // Ajoute un pays
        Pays pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        Pays savedPays = paysRepository.save(pays);

        // Teste la récupération par ID
        mockMvc.perform(get("/api/v1/pays/{id}", savedPays.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedPays.getId()))
                .andExpect(jsonPath("$.code").value("FRA"));
    }

    @Test
    void getPaysById_WithNonExistingId_ShouldReturn404() throws Exception {
        // Teste avec un ID qui n'existe pas
        mockMvc.perform(get("/api/v1/pays/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletePays_WithExistingId_ShouldReturn204() throws Exception {
        // Ajoute un pays
        Pays pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
        Pays savedPays = paysRepository.save(pays);

        // Teste la suppression
        mockMvc.perform(delete("/api/v1/pays/{id}", savedPays.getId()))
                .andExpect(status().isNoContent());       // Vérifie code 204
    }
}
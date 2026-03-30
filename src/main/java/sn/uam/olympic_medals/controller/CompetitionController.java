package sn.uam.olympic_medals.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import sn.uam.olympic_medals.dto.request.CompetitionRequestDTO;
import sn.uam.olympic_medals.dto.response.CompetitionResponseDTO;
import sn.uam.olympic_medals.service.CompetitionService;

@RestController                     // Contrôleur REST
@RequestMapping("/api/v1/competitions") // URL de base
public class CompetitionController {

    private final CompetitionService competitionService;  // Service injecté

    public CompetitionController(CompetitionService competitionService) {
        this.competitionService = competitionService;
    }

    // GET /competitions - Liste toutes les compétitions
    @GetMapping
    public ResponseEntity<List<CompetitionResponseDTO>> findAll() {
        return ResponseEntity.ok(competitionService.findAll());
    }

    // GET /competitions/{id} - Détails d'une compétition
    @GetMapping("/{id}")
    public ResponseEntity<CompetitionResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(competitionService.findById(id));
    }

    // POST /competitions - Créer une compétition
    @PostMapping
    public ResponseEntity<CompetitionResponseDTO> save(@Valid @RequestBody CompetitionRequestDTO competitionDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(competitionService.save(competitionDTO));
    }

    // PUT /competitions/{id} - Modifier une compétition
    @PutMapping("/{id}")
    public ResponseEntity<CompetitionResponseDTO> update(@PathVariable Long id, 
                                                           @Valid @RequestBody CompetitionRequestDTO competitionDTO) {
        return ResponseEntity.ok(competitionService.update(id, competitionDTO));
    }

    // DELETE /competitions/{id} - Supprimer une compétition
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        competitionService.delete(id);
        return ResponseEntity.noContent().build();  // 204 No Content
    }
}
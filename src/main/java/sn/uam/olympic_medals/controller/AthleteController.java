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
import sn.uam.olympic_medals.dto.request.AthleteRequestDTO;
import sn.uam.olympic_medals.dto.response.AthleteResponseDTO;
import sn.uam.olympic_medals.service.AthleteService;

@RestController                     // Contrôleur REST
@RequestMapping("/api/v1/athletes") // URL de base
public class AthleteController {

    private final AthleteService athleteService;  // Service injecté

    public AthleteController(AthleteService athleteService) {
        this.athleteService = athleteService;
    }

    // GET /athletes - Liste tous les athlètes
    @GetMapping
    public ResponseEntity<List<AthleteResponseDTO>> findAll() {
        return ResponseEntity.ok(athleteService.findAll());
    }

    // GET /athletes/{id} - Détails d'un athlète
    @GetMapping("/{id}")
    public ResponseEntity<AthleteResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(athleteService.findById(id));
    }

    // GET /athletes/pays/{paysId} - Athlètes d'un pays
    @GetMapping("/pays/{paysId}")
    public ResponseEntity<List<AthleteResponseDTO>> findByPaysId(@PathVariable Long paysId) {
        return ResponseEntity.ok(athleteService.findByPaysId(paysId));
    }

    // POST /athletes - Créer un athlète
    @PostMapping
    public ResponseEntity<AthleteResponseDTO> save(@Valid @RequestBody AthleteRequestDTO athleteDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(athleteService.save(athleteDTO));
    }

    // PUT /athletes/{id} - Modifier un athlète
    @PutMapping("/{id}")
    public ResponseEntity<AthleteResponseDTO> update(@PathVariable Long id, 
                                                       @Valid @RequestBody AthleteRequestDTO athleteDTO) {
        return ResponseEntity.ok(athleteService.update(id, athleteDTO));
    }

    // DELETE /athletes/{id} - Supprimer un athlète
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        athleteService.delete(id);
        return ResponseEntity.noContent().build();  // 204 No Content
    }
}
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
import sn.uam.olympic_medals.dto.request.PaysRequestDTO;
import sn.uam.olympic_medals.dto.response.PaysResponseDTO;
import sn.uam.olympic_medals.service.PaysService;

@RestController                     // Contrôleur REST
@RequestMapping("/api/v1/pays")     // URL de base
public class PaysController {

    private final PaysService paysService;  // Service injecté

    public PaysController(PaysService paysService) {
        this.paysService = paysService;
    }

    // GET /pays - Liste tous les pays
    @GetMapping
    public ResponseEntity<List<PaysResponseDTO>> findAll() {
        return ResponseEntity.ok(paysService.findAll());
    }

    // GET /pays/{id} - Détails d'un pays
    @GetMapping("/{id}")
    public ResponseEntity<PaysResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(paysService.findById(id));
    }

    // POST /pays - Créer un pays
    @PostMapping
    public ResponseEntity<PaysResponseDTO> save(@Valid @RequestBody PaysRequestDTO paysDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paysService.save(paysDTO));
    }

    // PUT /pays/{id} - Modifier un pays
    @PutMapping("/{id}")
    public ResponseEntity<PaysResponseDTO> update(@PathVariable Long id, 
                                                   @Valid @RequestBody PaysRequestDTO paysDTO) {
        return ResponseEntity.ok(paysService.update(id, paysDTO));
    }

    // DELETE /pays/{id} - Supprimer un pays
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        paysService.delete(id);
        return ResponseEntity.noContent().build();  // 204 No Content
    }
}
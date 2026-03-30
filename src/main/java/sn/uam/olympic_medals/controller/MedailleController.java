package sn.uam.olympic_medals.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import sn.uam.olympic_medals.dto.request.MedailleRequestDTO;
import sn.uam.olympic_medals.dto.response.MedailleResponseDTO;
import sn.uam.olympic_medals.service.MedailleService;

@RestController                     // Contrôleur REST
@RequestMapping("/api/v1/medailles") // URL de base
public class MedailleController {

    private final MedailleService medailleService;  // Service injecté

    public MedailleController(MedailleService medailleService) {
        this.medailleService = medailleService;
    }

    // GET /medailles - Liste toutes les médailles
    @GetMapping
    public ResponseEntity<List<MedailleResponseDTO>> findAll() {
        return ResponseEntity.ok(medailleService.findAll());
    }

    // GET /medailles/{id} - Détails d'une médaille
    @GetMapping("/{id}")
    public ResponseEntity<MedailleResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(medailleService.findById(id));
    }

    // GET /medailles/athlete/{athleteId} - Médailles d'un athlète
    @GetMapping("/athlete/{athleteId}")
    public ResponseEntity<List<MedailleResponseDTO>> findByAthleteId(@PathVariable Long athleteId) {
        return ResponseEntity.ok(medailleService.findByAthleteId(athleteId));
    }

    // GET /medailles/competition/{competitionId} - Médailles d'une compétition
    @GetMapping("/competition/{competitionId}")
    public ResponseEntity<List<MedailleResponseDTO>> findByCompetitionId(@PathVariable Long competitionId) {
        return ResponseEntity.ok(medailleService.findByCompetitionId(competitionId));
    }

    // POST /medailles - Attribuer une médaille
    @PostMapping
    public ResponseEntity<MedailleResponseDTO> save(@Valid @RequestBody MedailleRequestDTO medailleDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medailleService.save(medailleDTO));
    }
}
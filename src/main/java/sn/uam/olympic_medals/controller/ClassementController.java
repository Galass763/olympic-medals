package sn.uam.olympic_medals.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import sn.uam.olympic_medals.dto.response.ClassementResponseDTO;
import sn.uam.olympic_medals.service.ClassementService;

@RestController                     // Contrôleur REST
@RequestMapping("/api/v1/classement") // URL de base pour le classement
public class ClassementController {

    private final ClassementService classementService;  // Service injecté

    public ClassementController(ClassementService classementService) {
        this.classementService = classementService;
    }

    // GET /classement - Classement général
    // Paramètre ?tri=or (médailles d'or) ou ?tri=points (système de points)
    @GetMapping
    public ResponseEntity<List<ClassementResponseDTO>> getClassement(
            @RequestParam(required = false, defaultValue = "total") String tri) {
        return ResponseEntity.ok(classementService.getClassement(tri));
    }

    // GET /classement/pays/{paysId} - Statistiques d'un pays spécifique
    @GetMapping("/pays/{paysId}")
    public ResponseEntity<ClassementResponseDTO> getStatsPays(@PathVariable Long paysId) {
        return ResponseEntity.ok(classementService.getStatsPays(paysId));
    }
}
package sn.uam.olympic_medals.dto.mapper;

import org.springframework.stereotype.Component;

import sn.uam.olympic_medals.dto.request.MedailleRequestDTO;
import sn.uam.olympic_medals.dto.response.MedailleResponseDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;

@Component                           // Déclare un bean Spring
public class MedailleMapper {
    
    // Convertit Entité Medaille → DTO de réponse
    public MedailleResponseDTO toDto(Medaille medaille) {
        if (medaille == null) return null;
        
        MedailleResponseDTO dto = new MedailleResponseDTO();
        dto.setId(medaille.getId());
        dto.setType(medaille.getType() != null ? medaille.getType().toString() : null);  // Enum → String
        dto.setDateObtention(medaille.getDateObtention());
        
        // Extraction des infos de l'athlète (pas l'objet complet)
        if (medaille.getAthlete() != null) {
            dto.setAthleteId(medaille.getAthlete().getId());
            dto.setAthleteNom(medaille.getAthlete().getNom());
            dto.setAthletePrenom(medaille.getAthlete().getPrenom());
            dto.setAthleteNomComplet(medaille.getAthlete().getPrenom() + " " + medaille.getAthlete().getNom());
            dto.setAthleteDiscipline(medaille.getAthlete().getDiscipline());
        }
        
        // Extraction des infos du pays
        if (medaille.getPays() != null) {
            dto.setPaysId(medaille.getPays().getId());
            dto.setPaysNom(medaille.getPays().getNom());
            dto.setPaysCode(medaille.getPays().getCode());
        }
        
        // Extraction des infos de la compétition
        if (medaille.getCompetition() != null) {
            dto.setCompetitionId(medaille.getCompetition().getId());
            dto.setCompetitionNom(medaille.getCompetition().getNom());
            dto.setCompetitionDiscipline(medaille.getCompetition().getDiscipline());
        }
        
        return dto;
    }
    
    // Convertit DTO de requête → Entité Medaille
    public Medaille toEntity(MedailleRequestDTO dto, Athlete athlete, Pays pays, Competition competition) {
        if (dto == null) return null;
        
        Medaille medaille = new Medaille();
        
        // Convertir String → Enum
        if (dto.getType() != null) {
            medaille.setType(Medaille.Type.valueOf(dto.getType()));  // "OR" → Medaille.Type.OR
        }
        
        medaille.setDateObtention(dto.getDateObtention());
        medaille.setAthlete(athlete);      // Attache l'athlète (objet complet)
        medaille.setPays(pays);            // Attache le pays (objet complet)
        medaille.setCompetition(competition); // Attache la compétition (objet complet)
        
        return medaille;
    }
}
package sn.uam.olympic_medals.dto.mapper;

import org.springframework.stereotype.Component;

import sn.uam.olympic_medals.dto.request.CompetitionRequestDTO;
import sn.uam.olympic_medals.dto.response.CompetitionResponseDTO;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Medaille;

@Component                           // Déclare un bean Spring
public class CompetitionMapper {
    
    // Convertit Entité Competition → DTO de réponse
    public CompetitionResponseDTO toDto(Competition competition) {
        if (competition == null) return null;
        
        CompetitionResponseDTO dto = new CompetitionResponseDTO();
        dto.setId(competition.getId());
        dto.setNom(competition.getNom());
        dto.setDiscipline(competition.getDiscipline());
        dto.setDateDebut(competition.getDateDebut());
        dto.setDateFin(competition.getDateFin());
        dto.setStatut(competition.getStatut() != null ? competition.getStatut().toString() : "PLANIFIEE");  // Convertit Enum en String
        
        // Comptage des médailles par type
        if (competition.getMedailles() != null) {
            dto.setNombreMedailles(competition.getMedailles().size());
            
            long or = competition.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.OR)
                .count();
            long argent = competition.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.ARGENT)
                .count();
            long bronze = competition.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.BRONZE)
                .count();
            
            dto.setMedaillesOr(or);
            dto.setMedaillesArgent(argent);
            dto.setMedaillesBronze(bronze);
        }
        
        return dto;
    }
    
    // Convertit DTO de requête → Entité Competition
    public Competition toEntity(CompetitionRequestDTO dto) {
        if (dto == null) return null;
        
        Competition competition = new Competition();
        competition.setNom(dto.getNom());
        competition.setDiscipline(dto.getDiscipline());
        competition.setDateDebut(dto.getDateDebut());
        competition.setDateFin(dto.getDateFin());
        // Le statut sera PLANIFIEE par défaut (dans l'entité)
        
        return competition;
    }
}
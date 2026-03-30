package sn.uam.olympic_medals.dto.mapper;

import org.springframework.stereotype.Component;

import sn.uam.olympic_medals.dto.request.PaysRequestDTO;
import sn.uam.olympic_medals.dto.response.PaysResponseDTO;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;

@Component                           // Déclare un bean Spring
public class PaysMapper {
    
    // Convertit Entité Pays → DTO de réponse
    public PaysResponseDTO toDto(Pays pays) {
        if (pays == null) return null;
        
        PaysResponseDTO dto = new PaysResponseDTO();
        dto.setId(pays.getId());
        dto.setCode(pays.getCode());
        dto.setNom(pays.getNom());
        dto.setDrapeau(pays.getDrapeau());
        
        // Comptage des athlètes (pas la liste complète)
        dto.setNombreAthletes(pays.getAthletes() != null ? pays.getAthletes().size() : 0);
        
        // Comptage des médailles par type
        if (pays.getMedailles() != null) {
            dto.setNombreMedailles(pays.getMedailles().size());
            
            long or = pays.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.OR)
                .count();
            long argent = pays.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.ARGENT)
                .count();
            long bronze = pays.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.BRONZE)
                .count();
            
            dto.setMedaillesOr(or);
            dto.setMedaillesArgent(argent);
            dto.setMedaillesBronze(bronze);
        }
        
        return dto;
    }
    
    // Convertit DTO de requête → Entité Pays
    public Pays toEntity(PaysRequestDTO dto) {
        if (dto == null) return null;
        
        Pays pays = new Pays();
        pays.setCode(dto.getCode());
        pays.setNom(dto.getNom());
        pays.setDrapeau(dto.getDrapeau());
        
        return pays;
    }
}
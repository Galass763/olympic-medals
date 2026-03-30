package sn.uam.olympic_medals.dto.mapper;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Component;

import sn.uam.olympic_medals.dto.request.AthleteRequestDTO;
import sn.uam.olympic_medals.dto.response.AthleteResponseDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;

@Component                           // Déclare un bean Spring
public class AthleteMapper {
    
    // Convertit Entité Athlete → DTO de réponse
    public AthleteResponseDTO toDto(Athlete athlete) {
        if (athlete == null) return null;
        
        AthleteResponseDTO dto = new AthleteResponseDTO();
        dto.setId(athlete.getId());
        dto.setNom(athlete.getNom());
        dto.setPrenom(athlete.getPrenom());
        dto.setNomComplet(athlete.getPrenom() + " " + athlete.getNom());  // Concaténation
        dto.setDateNaissance(athlete.getDateNaissance());
        dto.setAge(calculerAge(athlete.getDateNaissance()));               // Calcul de l'âge
        dto.setDiscipline(athlete.getDiscipline());
        
        // Extraction des infos du pays (pas l'objet complet)
        if (athlete.getPays() != null) {
            dto.setPaysId(athlete.getPays().getId());
            dto.setPaysNom(athlete.getPays().getNom());
            dto.setPaysCode(athlete.getPays().getCode());
        }
        
        // Comptage des médailles par type
        if (athlete.getMedailles() != null) {
            dto.setNombreMedailles(athlete.getMedailles().size());
            
            long or = athlete.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.OR)
                .count();
            long argent = athlete.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.ARGENT)
                .count();
            long bronze = athlete.getMedailles().stream()
                .filter(m -> m.getType() == Medaille.Type.BRONZE)
                .count();
            
            dto.setMedaillesOr(or);
            dto.setMedaillesArgent(argent);
            dto.setMedaillesBronze(bronze);
        }
        
        return dto;
    }
    
    // Convertit DTO de requête → Entité Athlete
    public Athlete toEntity(AthleteRequestDTO dto, Pays pays) {
        if (dto == null) return null;
        
        Athlete athlete = new Athlete();
        athlete.setNom(dto.getNom());
        athlete.setPrenom(dto.getPrenom());
        athlete.setDateNaissance(dto.getDateNaissance());
        athlete.setDiscipline(dto.getDiscipline());
        athlete.setPays(pays);  // Attache le pays (objet complet)
        
        return athlete;
    }
    
    // Calcule l'âge à partir de la date de naissance
    private int calculerAge(LocalDate dateNaissance) {
        if (dateNaissance == null) return 0;
        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }
}
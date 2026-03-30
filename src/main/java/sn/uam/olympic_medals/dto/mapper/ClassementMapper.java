package sn.uam.olympic_medals.dto.mapper;

import org.springframework.stereotype.Component;

import sn.uam.olympic_medals.dto.response.ClassementResponseDTO;
import sn.uam.olympic_medals.entity.Pays;

@Component                           // Déclare un bean Spring
public class ClassementMapper {
    
    // Convertit les données en DTO de classement
    // Prend: le pays + compteurs de médailles + rang
    public ClassementResponseDTO toDto(Pays pays, long or, long argent, long bronze, int rang) {
        if (pays == null) return null;
        
        ClassementResponseDTO dto = new ClassementResponseDTO();
        dto.setPaysId(pays.getId());
        dto.setPaysNom(pays.getNom());
        dto.setPaysCode(pays.getCode());
        dto.setRang(rang);                                    // Position dans le classement
        dto.setMedaillesOr(or);
        dto.setMedaillesArgent(argent);
        dto.setMedaillesBronze(bronze);
        dto.setTotalMedailles(or + argent + bronze);          // Total des médailles
        dto.setPoints((int)(or * 3 + argent * 2 + bronze));   // Or=3, Argent=2, Bronze=1
        
        return dto;
    }
}
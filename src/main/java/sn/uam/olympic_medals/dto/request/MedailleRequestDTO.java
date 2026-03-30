package sn.uam.olympic_medals.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class MedailleRequestDTO {
    //Attribut de la classe 
    
    @NotNull(message = "Le type de médaille est obligatoire")
    private String type;  // "OR", "ARGENT", "BRONZE"
    
    private LocalDate dateObtention;
    
    @NotNull(message = "L'ID de l'athlète est obligatoire")
    @Positive(message = "L'ID de l'athlète doit être positif")
    private Long athleteId;
    
    @NotNull(message = "L'ID de la compétition est obligatoire")
    @Positive(message = "L'ID de la compétition doit être positif")
    private Long competitionId;
    
    // Constructeurs
    public MedailleRequestDTO() {}
    
    // Getters et Setters
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public LocalDate getDateObtention() {
        return dateObtention;
    }
    
    public void setDateObtention(LocalDate dateObtention) {
        this.dateObtention = dateObtention;
    }
    
    public Long getAthleteId() {
        return athleteId;
    }
    
    public void setAthleteId(Long athleteId) {
        this.athleteId = athleteId;
    }
    
    public Long getCompetitionId() {
        return competitionId;
    }
    
    public void setCompetitionId(Long competitionId) {
        this.competitionId = competitionId;
    }
}
package sn.uam.olympic_medals.dto.response;

import java.time.LocalDate;

/**
 * DTO de réponse pour les médailles
 * Contient les détails de la médaille et les informations associées
 * (athlète, pays, compétition)
 */
public class MedailleResponseDTO {
    
    // Informations de la médaille
    private Long id;
    private String type;              // OR, ARGENT, BRONZE
    private LocalDate dateObtention;
    
    // Informations sur l'athlète (pas l'objet complet)
    private Long athleteId;
    private String athleteNom;
    private String athletePrenom;
    private String athleteNomComplet; // Concaténation prénom + nom
    private String athleteDiscipline;
    
    // Informations sur le pays (pas l'objet complet)
    private Long paysId;
    private String paysNom;
    private String paysCode;
    
    // Informations sur la compétition (pas l'objet complet)
    private Long competitionId;
    private String competitionNom;
    private String competitionDiscipline;
    
    // Constructeur par défaut
    public MedailleResponseDTO() {}
    
  
    // GETTERS ET SETTERS
  
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public String getAthleteNom() {
        return athleteNom;
    }
    
    public void setAthleteNom(String athleteNom) {
        this.athleteNom = athleteNom;
    }
    
    public String getAthletePrenom() {
        return athletePrenom;
    }
    
    public void setAthletePrenom(String athletePrenom) {
        this.athletePrenom = athletePrenom;
    }
    
    public String getAthleteNomComplet() {
        return athleteNomComplet;
    }
    
    public void setAthleteNomComplet(String athleteNomComplet) {
        this.athleteNomComplet = athleteNomComplet;
    }
    
    public String getAthleteDiscipline() {
        return athleteDiscipline;
    }
    
    public void setAthleteDiscipline(String athleteDiscipline) {
        this.athleteDiscipline = athleteDiscipline;
    }
    
    public Long getPaysId() {
        return paysId;
    }
    
    public void setPaysId(Long paysId) {
        this.paysId = paysId;
    }
    
    public String getPaysNom() {
        return paysNom;
    }
    
    public void setPaysNom(String paysNom) {
        this.paysNom = paysNom;
    }
    
    public String getPaysCode() {
        return paysCode;
    }
    
    public void setPaysCode(String paysCode) {
        this.paysCode = paysCode;
    }
    
    public Long getCompetitionId() {
        return competitionId;
    }
    
    public void setCompetitionId(Long competitionId) {
        this.competitionId = competitionId;
    }
    
    public String getCompetitionNom() {
        return competitionNom;
    }
    
    public void setCompetitionNom(String competitionNom) {
        this.competitionNom = competitionNom;
    }
    
    public String getCompetitionDiscipline() {
        return competitionDiscipline;
    }
    
    public void setCompetitionDiscipline(String competitionDiscipline) {
        this.competitionDiscipline = competitionDiscipline;
    }
}
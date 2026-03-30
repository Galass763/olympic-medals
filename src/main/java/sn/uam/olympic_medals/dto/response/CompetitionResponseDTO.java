package sn.uam.olympic_medals.dto.response;

import java.time.LocalDate;

/**
 * DTO de réponse pour les compétitions
 * Contient les informations d'une compétition et ses statistiques de médailles
 */
public class CompetitionResponseDTO {
    
    // Informations de base
    private Long id;
    private String nom;
    private String discipline;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;  // PLANIFIEE, EN_COURS, TERMINEE
    
    // Statistiques des médailles (compteurs)
    private long nombreMedailles;
    private long medaillesOr;
    private long medaillesArgent;
    private long medaillesBronze;
    
    // Constructeur par défaut
    public CompetitionResponseDTO() {}
    
   
    // GETTERS ET SETTERS
   
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getDiscipline() {
        return discipline;
    }
    
    public void setDiscipline(String discipline) {
        this.discipline = discipline;
    }
    
    public LocalDate getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public LocalDate getDateFin() {
        return dateFin;
    }
    
    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public long getNombreMedailles() {
        return nombreMedailles;
    }
    
    public void setNombreMedailles(long nombreMedailles) {
        this.nombreMedailles = nombreMedailles;
    }
    
    public long getMedaillesOr() {
        return medaillesOr;
    }
    
    public void setMedaillesOr(long medaillesOr) {
        this.medaillesOr = medaillesOr;
    }
    
    public long getMedaillesArgent() {
        return medaillesArgent;
    }
    
    public void setMedaillesArgent(long medaillesArgent) {
        this.medaillesArgent = medaillesArgent;
    }
    
    public long getMedaillesBronze() {
        return medaillesBronze;
    }
    
    public void setMedaillesBronze(long medaillesBronze) {
        this.medaillesBronze = medaillesBronze;
    }
}
package sn.uam.olympic_medals.dto.response;

import java.time.LocalDate;

/**
 * DTO de réponse pour les athlètes
 * Contient toutes les informations à envoyer au client
 * (Version allégée de l'entité Athlete)
 */
public class AthleteResponseDTO {
    
    // Identifiants
    private Long id;
    private String nom;
    private String prenom;
    private String nomComplet;          // Concaténation prénom + nom
    
    // Informations personnelles
    private LocalDate dateNaissance;
    private int age;                    // Calculé à partir de dateNaissance
    private String discipline;
    
    // Infos du pays (pas l'objet complet)
    private Long paysId;
    private String paysNom;
    private String paysCode;
    
    // Statistiques des médailles (compteurs, pas la liste)
    private long nombreMedailles;
    private long medaillesOr;
    private long medaillesArgent;
    private long medaillesBronze;
    
    // Constructeur par défaut
    public AthleteResponseDTO() {}
    
    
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
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getNomComplet() {
        return nomComplet;
    }
    
    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }
    
    public LocalDate getDateNaissance() {
        return dateNaissance;
    }
    
    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getDiscipline() {
        return discipline;
    }
    
    public void setDiscipline(String discipline) {
        this.discipline = discipline;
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
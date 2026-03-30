package sn.uam.olympic_medals.dto.response;

/**
 * DTO de réponse pour les pays
 * Contient les informations d'un pays et ses statistiques
 * (Version allégée de l'entité Pays)
 */
public class PaysResponseDTO {
    
    // Informations de base
    private Long id;
    private String code;       // Code pays (FRA, USA, SEN...)
    private String nom;
    private String drapeau;    // URL du drapeau
    
    // Statistiques (compteurs, pas les listes complètes)
    private long nombreAthletes;    // Nombre d'athlètes du pays
    private long nombreMedailles;   // Total des médailles
    private long medaillesOr;
    private long medaillesArgent;
    private long medaillesBronze;
    
    // Constructeur par défaut
    public PaysResponseDTO() {}
    

    // GETTERS ET SETTERS

    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getDrapeau() {
        return drapeau;
    }
    
    public void setDrapeau(String drapeau) {
        this.drapeau = drapeau;
    }
    
    public long getNombreAthletes() {
        return nombreAthletes;
    }
    
    public void setNombreAthletes(long nombreAthletes) {
        this.nombreAthletes = nombreAthletes;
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
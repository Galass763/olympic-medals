package sn.uam.olympic_medals.dto.response;

/**
 * DTO de réponse pour le classement des pays
 * Contient les statistiques complètes d'un pays pour le tableau des médailles
 */
public class ClassementResponseDTO {
    
    // Identifiants du pays
    private Long paysId;
    private String paysNom;
    private String paysCode;
    
    // Position dans le classement
    private int rang;
    
    // Compteurs de médailles
    private long medaillesOr;
    private long medaillesArgent;
    private long medaillesBronze;
    private long totalMedailles;          // Somme des trois
    
    // Classement par points (or=3, argent=2, bronze=1)
    private int points;
    
    // Constructeur par défaut
    public ClassementResponseDTO() {}
    
    
    // GETTERS ET SETTERS
    
    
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
    
    public int getRang() {
        return rang;
    }
    
    public void setRang(int rang) {
        this.rang = rang;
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
    
    public long getTotalMedailles() {
        return totalMedailles;
    }
    
    public void setTotalMedailles(long totalMedailles) {
        this.totalMedailles = totalMedailles;
    }
    
    public int getPoints() {
        return points;
    }
    
    public void setPoints(int points) {
        this.points = points;
    }
}
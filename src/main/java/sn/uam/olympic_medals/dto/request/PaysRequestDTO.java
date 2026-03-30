package sn.uam.olympic_medals.dto.request;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PaysRequestDTO {
    //Attribut de la classe
    
    @NotBlank(message = "Le code est obligatoire")
    @Size(min = 2, max = 3, message = "Le code doit avoir 2 ou 3 caractères")
    private String code;
    
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    
    private String drapeau;
    
    // Constructeurs
    public PaysRequestDTO() {}
    
    // Getters et Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getDrapeau() { return drapeau; }
    public void setDrapeau(String drapeau) { this.drapeau = drapeau; }
}
package sn.uam.olympic_medals.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

@Entity                              // Entité JPA, table "athlete"
@Table(name = "athlete")            // Nom de la table en base
public class Athlete {
    
   
    // IDENTIFIANT
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-incrément
    private Long id;

   
    // ATTRIBUTS
   
    @NotBlank(message = "Le nom est obligatoire")
    @Column(nullable = false)         // Champ obligatoire
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Column(nullable = false)
    private String prenom;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;

    @NotBlank(message = "La discipline est obligatoire")
    @Column(nullable = false)
    private String discipline;

   
    // RELATIONS
   
    
    // Relation N:1 avec Pays (plusieurs athlètes → un pays)
    @NotNull(message = "Le pays est obligatoire")
    @ManyToOne
    @JoinColumn(name = "pays_id", nullable = false)  // Clé étrangère
    private Pays pays;

    // Relation 1:N avec Medaille (un athlète → plusieurs médailles)
    @OneToMany(mappedBy = "athlete", cascade = CascadeType.ALL)
    private List<Medaille> medailles;

   
    // CONSTRUCTEURS
   
    public Athlete() {}

   
    // GETTERS ET SETTERS
   
    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateNaissance() {
        return this.dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getDiscipline() {
        return this.discipline;
    }

    public void setDiscipline(String discipline) {
        this.discipline = discipline;
    }

    public Pays getPays() {
        return this.pays;
    }

    public void setPays(Pays pays) {
        this.pays = pays;
    }

    public List<Medaille> getMedailles() {
        return this.medailles;
    }

    public void setMedailles(List<Medaille> medailles) {
        this.medailles = medailles;
    }
}
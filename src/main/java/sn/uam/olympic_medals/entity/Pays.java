package sn.uam.olympic_medals.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "pays")
public class Pays {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le code est obligatoire")
    @Column(unique = true, nullable = false, length = 3)
    private String code;

    @NotBlank(message = "Le nom est obligatoire")
    @Column(nullable = false)
    private String nom;

    private String drapeau;

    // Relation 1:N avec Athlete
    @OneToMany(mappedBy = "pays", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Athlete> athletes;

    // Relation 1:N avec Medaille
    @OneToMany(mappedBy = "pays", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Medaille> medailles;

    public Pays() {}

    public Pays(String code, String nom, String drapeau) {
        this.code = code;
        this.nom = nom;
        this.drapeau = drapeau;
    }

    // Getters et setters
    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDrapeau() {
        return this.drapeau;
    }

    public void setDrapeau(String drapeau) {
        this.drapeau = drapeau;
    }

    public List<Athlete> getAthletes() {
        return this.athletes;
    }

    public void setAthletes(List<Athlete> athletes) {
        this.athletes = athletes;
    }

    public List<Medaille> getMedailles() {
        return this.medailles;
    }

    public void setMedailles(List<Medaille> medailles) {
        this.medailles = medailles;
    }
}
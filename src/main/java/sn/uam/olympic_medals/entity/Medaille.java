package sn.uam.olympic_medals.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "medaille")
public class Medaille {

    // Énumération des types de médailles
    public enum Type { OR, ARGENT, BRONZE }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Le type de médaille est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    @Column(name = "date_obtention")
    private LocalDate dateObtention;

    // Relation N:1 avec Athlete
    @NotNull(message = "L'athlète est obligatoire")
    @ManyToOne
    @JoinColumn(name = "athlete_id", nullable = false)
    private Athlete athlete;

    // Relation N:1 avec Pays
    @NotNull(message = "Le pays est obligatoire")
    @ManyToOne
    @JoinColumn(name = "pays_id", nullable = false)
    private Pays pays;

    // Relation N:1 avec Competition
    @NotNull(message = "La compétition est obligatoire")
    @ManyToOne
    @JoinColumn(name = "competition_id", nullable = false)
    private Competition competition;

    public Medaille() {}

    // Getters et setters
    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Type getType() {
        return this.type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public LocalDate getDateObtention() {
        return this.dateObtention;
    }

    public void setDateObtention(LocalDate dateObtention) {
        this.dateObtention = dateObtention;
    }

    public Athlete getAthlete() {
        return this.athlete;
    }

    public void setAthlete(Athlete athlete) {
        this.athlete = athlete;
    }

    public Pays getPays() {
        return this.pays;
    }

    public void setPays(Pays pays) {
        this.pays = pays;
    }

    public Competition getCompetition() {
        return this.competition;
    }

    public void setCompetition(Competition competition) {
        this.competition = competition;
    }
}
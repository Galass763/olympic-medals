package sn.uam.olympic_medals.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Pays;

@Repository
public interface AthleteRepository extends JpaRepository<Athlete, Long> {

    // Récupérer tous les athlètes d'un pays
    List<Athlete> findByPaysId(Long paysId);

    // Chercher par discipline
    List<Athlete> findByDiscipline(String discipline);

    //Recherche par nom et prenom d'un athlete
    List<Athlete> findByNomAndPrenom(String nom, String prenom);
    //Recherche par pays d'un athlete
    List<Athlete> findByPays(Pays pays);

    //Recherche par tranche d'age
    List<Athlete> findByDateNaissanceBetween(LocalDate debut, LocalDate fin);

     // Récupère un athlète avec ses médailles (évite N+1)
    @Query("SELECT a FROM Athlete a LEFT JOIN FETCH a.medailles WHERE a.id = :id")
    Optional<Athlete> findByIdWithMedailles(@Param("id") Long id);
    
    // Récupère tous les athlètes d'un pays avec leurs médailles (évite N+1)
    @Query("SELECT a FROM Athlete a LEFT JOIN FETCH a.medailles WHERE a.pays.id = :paysId")
    List<Athlete> findByPaysIdWithMedailles(@Param("paysId") Long paysId);
    
    // Récupère les athlètes qui ont des médailles
    @Query("SELECT DISTINCT a FROM Athlete a JOIN a.medailles m")
    List<Athlete> findAthletesAvecMedailles();
    
    // Récupère les athlètes sans médaille
    @Query("SELECT a FROM Athlete a WHERE a.medailles IS EMPTY")
    List<Athlete> findAthletesSansMedaille();
}
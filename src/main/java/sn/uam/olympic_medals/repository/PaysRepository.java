package sn.uam.olympic_medals.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import sn.uam.olympic_medals.entity.Pays;



@Repository
public interface PaysRepository extends JpaRepository<Pays, Long> {

    // Chercher un pays par son code (ex: "SEN", "FRA")
    Optional<Pays> findByCode(String code);

    // Vérifier si un code existe déjà
    boolean existsByCode(String code);

     // Récupère tous les pays avec leurs médailles (évite N+1)
    @Query("SELECT p FROM Pays p LEFT JOIN FETCH p.medailles")
    List<Pays> findAllWithMedailles();
    
    // Récupère un pays avec ses athlètes (évite N+1)
    @Query("SELECT p FROM Pays p LEFT JOIN FETCH p.athletes WHERE p.id = :id")
    Optional<Pays> findByIdWithAthletes(@Param("id") Long id);
    
    // Récupère un pays avec ses médailles (évite N+1)
    @Query("SELECT p FROM Pays p LEFT JOIN FETCH p.medailles WHERE p.id = :id")
    Optional<Pays> findByIdWithMedailles(@Param("id") Long id);
    
    // Récupère tous les pays avec leurs athlètes (évite N+1)
    @Query("SELECT p FROM Pays p LEFT JOIN FETCH p.athletes")
    List<Pays> findAllWithAthletes();
}


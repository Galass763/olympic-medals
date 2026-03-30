package sn.uam.olympic_medals.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Medaille.Type;

@Repository
public interface MedailleRepository extends JpaRepository<Medaille, Long> {

    // Médailles d'un athlète
    List<Medaille> findByAthleteId(Long athleteId);

    // Médailles d'une compétition
    List<Medaille> findByCompetitionId(Long competitionId);

    // Médailles d'un pays
    List<Medaille> findByPaysId(Long paysId);

    // Médailles d'un pays par type (OR, ARGENT, BRONZE)
    List<Medaille> findByPaysIdAndType(Long paysId, Type type);
    
    //  AJOUTE CETTE MÉTHODE - Vérifie si un athlète a déjà une médaille dans une compétition
    boolean existsByAthleteIdAndCompetitionId(Long athleteId, Long competitionId);

    // Classement : compter les médailles par pays et par type
    @Query("SELECT m.pays.id, m.pays.nom, m.pays.code, " +
           "SUM(CASE WHEN m.type = 'OR' THEN 1 ELSE 0 END) as or_count, " +
           "SUM(CASE WHEN m.type = 'ARGENT' THEN 1 ELSE 0 END) as argent_count, " +
           "SUM(CASE WHEN m.type = 'BRONZE' THEN 1 ELSE 0 END) as bronze_count " +
           "FROM Medaille m GROUP BY m.pays.id, m.pays.nom, m.pays.code")
    List<Object[]> getClassementRaw();

    // Classement par points (or=3, argent=2, bronze=1)
@Query("SELECT m.pays.id, m.pays.nom, m.pays.code, " +
       "SUM(CASE WHEN m.type = 'OR' THEN 3 " +
           "WHEN m.type = 'ARGENT' THEN 2 " +
           "WHEN m.type = 'BRONZE' THEN 1 ELSE 0 END) as points " +
       "FROM Medaille m GROUP BY m.pays.id, m.pays.nom, m.pays.code " +
       "ORDER BY points DESC")
List<Object[]> getClassementParPoints();
    
    // Médailles d'une compétition avec détails (évite N+1)
    @Query("SELECT m FROM Medaille m " +
           "JOIN FETCH m.athlete a " +
           "JOIN FETCH m.pays p " +
           "WHERE m.competition.id = :competitionId")
    List<Medaille> findByCompetitionIdWithDetails(@Param("competitionId") Long competitionId);
    
    // Statistiques par discipline
    @Query("SELECT m.athlete.discipline, COUNT(m), " +
           "SUM(CASE WHEN m.type = 'OR' THEN 1 ELSE 0 END) " +
           "FROM Medaille m GROUP BY m.athlete.discipline")
    List<Object[]> getStatistiquesParDiscipline();
}
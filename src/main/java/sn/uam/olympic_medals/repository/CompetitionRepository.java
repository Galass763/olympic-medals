package sn.uam.olympic_medals.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.entity.Competition.Statut;

@Repository
public interface CompetitionRepository extends JpaRepository<Competition, Long> {

    // Récupérer les compétitions par statut (ex: EN_COURS)
    List<Competition> findByStatut(Statut statut);

    // Récupérer les compétitions par discipline
    List<Competition> findByDiscipline(String discipline);
}

package sn.uam.olympic_medals.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.uam.olympic_medals.dto.mapper.ClassementMapper;
import sn.uam.olympic_medals.dto.response.ClassementResponseDTO;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.MedailleRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@Service
@Transactional(readOnly = true)
public class ClassementServiceImpl implements ClassementService {

    // Logger pour tracer les performances
    private static final Logger log = LoggerFactory.getLogger(ClassementServiceImpl.class);

    private final MedailleRepository medailleRepository;
    private final PaysRepository paysRepository;
    private final ClassementMapper classementMapper;

    public ClassementServiceImpl(MedailleRepository medailleRepository,
                                 PaysRepository paysRepository,
                                 ClassementMapper classementMapper) {
        this.medailleRepository = medailleRepository;
        this.paysRepository = paysRepository;
        this.classementMapper = classementMapper;
    }

    // Mise en cache du classement pour améliorer les performances
    @Override
    @Cacheable(value = "classement", key = "#tri")
    public List<ClassementResponseDTO> getClassement(String tri) {
        long startTime = System.currentTimeMillis();
        log.info("Calcul du classement - Tri: {}", tri);
        
        // Récupérer toutes les médailles
        List<Medaille> toutesLesMedailles = medailleRepository.findAll();
        
        // Regrouper les statistiques par pays
        Map<Long, StatistiquesPays> statsMap = new HashMap<>();
        
        for (Medaille m : toutesLesMedailles) {
            Long paysId = m.getPays().getId();
            StatistiquesPays stats = statsMap.getOrDefault(paysId, new StatistiquesPays());
            
            switch (m.getType()) {
                case OR:
                    stats.or++;
                    break;
                case ARGENT:
                    stats.argent++;
                    break;
                case BRONZE:
                    stats.bronze++;
                    break;
            }
            stats.total++;
            
            statsMap.put(paysId, stats);
        }
        
        // Créer la liste des DTOs
        List<ClassementResponseDTO> classement = new ArrayList<>();
        int rang = 1;
        
        for (Map.Entry<Long, StatistiquesPays> entry : statsMap.entrySet()) {
            Pays pays = paysRepository.findById(entry.getKey())
                .orElse(null);
            
            if (pays != null) {
                ClassementResponseDTO dto = classementMapper.toDto(
                    pays, 
                    entry.getValue().or, 
                    entry.getValue().argent, 
                    entry.getValue().bronze,
                    rang++
                );
                classement.add(dto);
            }
        }
        
        // Trier selon le paramètre
        switch (tri) {
            case "or":
                classement.sort(Comparator.comparingLong(ClassementResponseDTO::getMedaillesOr).reversed());
                break;
            case "argent":
                classement.sort(Comparator.comparingLong(ClassementResponseDTO::getMedaillesArgent).reversed());
                break;
            case "bronze":
                classement.sort(Comparator.comparingLong(ClassementResponseDTO::getMedaillesBronze).reversed());
                break;
            case "points":
                classement.sort(Comparator.comparingInt(ClassementResponseDTO::getPoints).reversed());
                break;
            default: // total
                classement.sort(Comparator.comparingLong(ClassementResponseDTO::getTotalMedailles).reversed());
                break;
        }
        
        // Mettre à jour les rangs après tri
        for (int i = 0; i < classement.size(); i++) {
            classement.get(i).setRang(i + 1);
        }
        
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("Classement calculé en {} ms (tri: {}, pays: {})", executionTime, tri, classement.size());
        
        // Alerte si la requête dépasse 500ms
        if (executionTime > 500) {
            log.warn(" Performance lente: getClassement({}) a pris {} ms (>500ms)", tri, executionTime);
        }
        
        return classement;
    }

    @Override
    public ClassementResponseDTO getStatsPays(Long paysId) {
        long startTime = System.currentTimeMillis();
        log.info("Calcul des statistiques pour le pays ID: {}", paysId);
        
         // Vérifie l'existence du pays
        Pays pays = paysRepository.findById(paysId)
            .orElseThrow(() -> new ResourceNotFoundException("Pays non trouvé avec l'id : " + paysId));

        // Récupère toutes les médailles du pays
        List<Medaille> medailles = medailleRepository.findByPaysId(paysId);
        
        // Compte les médailles par type (or, argent, bronze)
        long or = medailles.stream()
            .filter(m -> m.getType() == Medaille.Type.OR)
            .count();
        long argent = medailles.stream()
            .filter(m -> m.getType() == Medaille.Type.ARGENT)
            .count();
        long bronze = medailles.stream()
            .filter(m -> m.getType() == Medaille.Type.BRONZE)
            .count();
        
        // Convertit en DTO
        ClassementResponseDTO result = classementMapper.toDto(pays, or, argent, bronze, 0);
        // Log du résultat et du temps d'exécution
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("Statistiques calculées en {} ms - Pays: {}, Or: {}, Argent: {}, Bronze: {}", 
                 executionTime, pays.getNom(), or, argent, bronze);
        
        return result;
    }
    
    // Classe interne pour regrouper les statistiques
    private static class StatistiquesPays {
        long or = 0;
        long argent = 0;
        long bronze = 0;
        long total = 0;
    }
}
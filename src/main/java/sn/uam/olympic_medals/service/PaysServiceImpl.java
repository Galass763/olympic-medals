package sn.uam.olympic_medals.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import sn.uam.olympic_medals.dto.mapper.PaysMapper;
import sn.uam.olympic_medals.dto.request.PaysRequestDTO;
import sn.uam.olympic_medals.dto.response.PaysResponseDTO;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.DuplicateResourceException;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.PaysRepository;

@Service
public class PaysServiceImpl implements PaysService {

    // Logger pour tracer les performances
    private static final Logger log = LoggerFactory.getLogger(PaysServiceImpl.class);

    private final PaysRepository paysRepository;
    private final PaysMapper paysMapper;

    public PaysServiceImpl(PaysRepository paysRepository, PaysMapper paysMapper) {
        this.paysRepository = paysRepository;
        this.paysMapper = paysMapper;
    }

    // Récupère tous les pays avec mesure de performance
    @Override
    public List<PaysResponseDTO> findAll() {
        long startTime = System.currentTimeMillis();
        
        List<PaysResponseDTO> result = paysRepository.findAll()
            .stream()
            .map(paysMapper::toDto)
            .collect(Collectors.toList());
        
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("findAll() exécuté en {} ms", executionTime);
        
        // Alerte si la requête dépasse 500ms
        if (executionTime > 500) {
            log.warn("⚠️ Performance lente: findAll() a pris {} ms (>500ms)", executionTime);
        }
        
        return result;
    }

    // Récupère un pays par son ID
    @Override
    public PaysResponseDTO findById(Long id) {
        long startTime = System.currentTimeMillis();
        
        Pays pays = paysRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Pays non trouvé avec l'id : " + id));
        
        PaysResponseDTO result = paysMapper.toDto(pays);
        
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("findById({}) exécuté en {} ms", id, executionTime);
        
        return result;
    }

    // Crée un nouveau pays avec vérification d'unicité du code
    @Override
    public PaysResponseDTO save(PaysRequestDTO paysDTO) {
        long startTime = System.currentTimeMillis();
        log.info("Tentative de création du pays - Code: {}, Nom: {}", paysDTO.getCode(), paysDTO.getNom());
        
        // Vérifie que le code n'existe pas déjà
        if (paysRepository.existsByCode(paysDTO.getCode())) {
            log.warn("Échec de création - Le code {} existe déjà", paysDTO.getCode());
            throw new DuplicateResourceException("Un pays avec le code " + paysDTO.getCode() + " existe déjà");
        }
        
        Pays pays = paysMapper.toEntity(paysDTO);
        Pays savedPays = paysRepository.save(pays);
        
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("Pays créé avec succès - ID: {}, Code: {}, Nom: {} ({} ms)", 
                 savedPays.getId(), savedPays.getCode(), savedPays.getNom(), executionTime);
        
        return paysMapper.toDto(savedPays);
    }

    // Modifie un pays existant
    @Override
    public PaysResponseDTO update(Long id, PaysRequestDTO paysDTO) {
        long startTime = System.currentTimeMillis();
        log.info("Tentative de modification du pays ID: {}", id);
        
        // Vérifie que le pays existe
        Pays existing = paysRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Pays non trouvé avec l'id : " + id));
        
        // Vérifie l'unicité du code si modifié
        if (!existing.getCode().equals(paysDTO.getCode()) && 
            paysRepository.existsByCode(paysDTO.getCode())) {
            log.warn("Échec de modification - Le code {} existe déjà", paysDTO.getCode());
            throw new DuplicateResourceException("Un pays avec le code " + paysDTO.getCode() + " existe déjà");
        }
        
        // Met à jour les champs
        existing.setNom(paysDTO.getNom());
        existing.setCode(paysDTO.getCode());
        existing.setDrapeau(paysDTO.getDrapeau());
        
        Pays updatedPays = paysRepository.save(existing);
        
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("Pays modifié avec succès - ID: {}, Code: {}, Nom: {} ({} ms)", 
                 updatedPays.getId(), updatedPays.getCode(), updatedPays.getNom(), executionTime);
        
        return paysMapper.toDto(updatedPays);
    }

    // Supprime un pays
    @Override
    public void delete(Long id) {
        long startTime = System.currentTimeMillis();
        log.info("Tentative de suppression du pays ID: {}", id);
        
        // Vérifie que le pays existe avant suppression
        if (!paysRepository.existsById(id)) {
            log.warn("Échec de suppression - Pays ID {} non trouvé", id);
            throw new ResourceNotFoundException("Pays non trouvé avec l'id : " + id);
        }
        
        paysRepository.deleteById(id);
        
        long executionTime = System.currentTimeMillis() - startTime;
        log.info("Pays supprimé avec succès - ID: {} ({} ms)", id, executionTime);
    }
}
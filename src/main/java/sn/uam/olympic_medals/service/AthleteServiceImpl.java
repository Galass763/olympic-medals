package sn.uam.olympic_medals.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.uam.olympic_medals.dto.mapper.AthleteMapper;
import sn.uam.olympic_medals.dto.request.AthleteRequestDTO;
import sn.uam.olympic_medals.dto.response.AthleteResponseDTO;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.PaysRepository;

@Service
@Transactional
public class AthleteServiceImpl implements AthleteService {

    private final AthleteRepository athleteRepository;
    private final PaysRepository paysRepository;
    private final AthleteMapper athleteMapper;

    public AthleteServiceImpl(AthleteRepository athleteRepository, 
                              PaysRepository paysRepository,
                              AthleteMapper athleteMapper) {
        this.athleteRepository = athleteRepository;
        this.paysRepository = paysRepository;
        this.athleteMapper = athleteMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AthleteResponseDTO> findAll() {
        return athleteRepository.findAll()
            .stream()
            .map(athleteMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AthleteResponseDTO findById(Long id) {
        Athlete athlete = athleteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Athlète non trouvé avec l'id : " + id));
        return athleteMapper.toDto(athlete);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AthleteResponseDTO> findByPaysId(Long paysId) {
        // Vérifier que le pays existe
        if (!paysRepository.existsById(paysId)) {
            throw new ResourceNotFoundException("Pays non trouvé avec l'id : " + paysId);
        }
        
        return athleteRepository.findByPaysId(paysId)
            .stream()
            .map(athleteMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public AthleteResponseDTO save(AthleteRequestDTO athleteDTO) {
        // Récupérer le pays (entité)
        Pays pays = paysRepository.findById(athleteDTO.getPaysId())
            .orElseThrow(() -> new ResourceNotFoundException("Pays non trouvé avec l'id : " + athleteDTO.getPaysId()));
        
        // Convertir DTO → Entité
        Athlete athlete = athleteMapper.toEntity(athleteDTO, pays);
        
        // Sauvegarder
        Athlete savedAthlete = athleteRepository.save(athlete);
        
        // Retourner DTO
        return athleteMapper.toDto(savedAthlete);
    }

    @Override
    public AthleteResponseDTO update(Long id, AthleteRequestDTO athleteDTO) {
        // Vérifier que l'athlète existe
        Athlete existing = athleteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Athlète non trouvé avec l'id : " + id));
        
        // Mettre à jour les champs simples
        existing.setNom(athleteDTO.getNom());
        existing.setPrenom(athleteDTO.getPrenom());
        existing.setDateNaissance(athleteDTO.getDateNaissance());
        existing.setDiscipline(athleteDTO.getDiscipline());
        
        // Mettre à jour le pays si nécessaire
        if (athleteDTO.getPaysId() != null) {
            Pays pays = paysRepository.findById(athleteDTO.getPaysId())
                .orElseThrow(() -> new ResourceNotFoundException("Pays non trouvé avec l'id : " + athleteDTO.getPaysId()));
            existing.setPays(pays);
        }
        
        // Sauvegarder
        Athlete updatedAthlete = athleteRepository.save(existing);
        
        // Retourner DTO
        return athleteMapper.toDto(updatedAthlete);
    }

    @Override
    public void delete(Long id) {
        if (!athleteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Athlète non trouvé avec l'id : " + id);
        }
        athleteRepository.deleteById(id);
    }
}
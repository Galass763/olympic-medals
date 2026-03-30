package sn.uam.olympic_medals.service;

import sn.uam.olympic_medals.dto.request.MedailleRequestDTO;
import sn.uam.olympic_medals.dto.response.MedailleResponseDTO;
import sn.uam.olympic_medals.dto.mapper.MedailleMapper;
import sn.uam.olympic_medals.entity.Medaille;
import sn.uam.olympic_medals.entity.Athlete;
import sn.uam.olympic_medals.entity.Pays;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.exception.BadRequestException;
import sn.uam.olympic_medals.repository.MedailleRepository;
import sn.uam.olympic_medals.repository.AthleteRepository;
import sn.uam.olympic_medals.repository.CompetitionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MedailleServiceImpl implements MedailleService {

    private final MedailleRepository medailleRepository;
    private final AthleteRepository athleteRepository;
    private final CompetitionRepository competitionRepository;
    private final MedailleMapper medailleMapper;

    public MedailleServiceImpl(MedailleRepository medailleRepository,
                               AthleteRepository athleteRepository,
                               CompetitionRepository competitionRepository,
                               MedailleMapper medailleMapper) {
        this.medailleRepository = medailleRepository;
        this.athleteRepository = athleteRepository;
        this.competitionRepository = competitionRepository;
        this.medailleMapper = medailleMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedailleResponseDTO> findAll() {
        return medailleRepository.findAll()
            .stream()
            .map(medailleMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public MedailleResponseDTO findById(Long id) {
        Medaille medaille = medailleRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Médaille non trouvée avec l'id : " + id));
        return medailleMapper.toDto(medaille);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedailleResponseDTO> findByAthleteId(Long athleteId) {
        if (!athleteRepository.existsById(athleteId)) {
            throw new ResourceNotFoundException("Athlète non trouvé avec l'id : " + athleteId);
        }
        
        return medailleRepository.findByAthleteId(athleteId)
            .stream()
            .map(medailleMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedailleResponseDTO> findByCompetitionId(Long competitionId) {
        if (!competitionRepository.existsById(competitionId)) {
            throw new ResourceNotFoundException("Compétition non trouvée avec l'id : " + competitionId);
        }
        
        return medailleRepository.findByCompetitionId(competitionId)
            .stream()
            .map(medailleMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public MedailleResponseDTO save(MedailleRequestDTO medailleDTO) {
        // Vérifier que l'athlète existe
        Athlete athlete = athleteRepository.findById(medailleDTO.getAthleteId())
            .orElseThrow(() -> new ResourceNotFoundException("Athlète non trouvé avec l'id : " + medailleDTO.getAthleteId()));
        
        // Vérifier que la compétition existe
        Competition competition = competitionRepository.findById(medailleDTO.getCompetitionId())
            .orElseThrow(() -> new ResourceNotFoundException("Compétition non trouvée avec l'id : " + medailleDTO.getCompetitionId()));
        
        // Règle métier : un athlète ne peut pas avoir 2 médailles dans la même compétition
        boolean exists = medailleRepository.existsByAthleteIdAndCompetitionId(
            medailleDTO.getAthleteId(), medailleDTO.getCompetitionId());
        if (exists) {
            throw new BadRequestException("Cet athlète a déjà une médaille dans cette compétition");
        }
        
        // Le pays est celui de l'athlète
        Pays pays = athlete.getPays();
        
        // Convertir DTO → Entité
        Medaille medaille = medailleMapper.toEntity(medailleDTO, athlete, pays, competition);
        
        // Sauvegarder
        Medaille savedMedaille = medailleRepository.save(medaille);
        
        // Retourner DTO
        return medailleMapper.toDto(savedMedaille);
    }
}
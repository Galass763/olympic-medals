package sn.uam.olympic_medals.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.uam.olympic_medals.dto.mapper.CompetitionMapper;
import sn.uam.olympic_medals.dto.request.CompetitionRequestDTO;
import sn.uam.olympic_medals.dto.response.CompetitionResponseDTO;
import sn.uam.olympic_medals.entity.Competition;
import sn.uam.olympic_medals.exception.BadRequestException;
import sn.uam.olympic_medals.exception.ResourceNotFoundException;
import sn.uam.olympic_medals.repository.CompetitionRepository;

@Service
@Transactional
public class CompetitionServiceImpl implements CompetitionService {

    private final CompetitionRepository competitionRepository;
    private final CompetitionMapper competitionMapper;

    public CompetitionServiceImpl(CompetitionRepository competitionRepository, 
                                  CompetitionMapper competitionMapper) {
        this.competitionRepository = competitionRepository;
        this.competitionMapper = competitionMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompetitionResponseDTO> findAll() {
        return competitionRepository.findAll()
            .stream()
            .map(competitionMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CompetitionResponseDTO findById(Long id) {
        Competition competition = competitionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Compétition non trouvée avec l'id : " + id));
        return competitionMapper.toDto(competition);
    }

    @Override
    public CompetitionResponseDTO save(CompetitionRequestDTO competitionDTO) {
        // Règle métier : la date de fin doit être après la date de début
        if (competitionDTO.getDateFin() != null && 
            competitionDTO.getDateFin().isBefore(competitionDTO.getDateDebut())) {
            throw new BadRequestException("La date de fin doit être après la date de début");
        }
        
        // Convertir DTO → Entité
        Competition competition = competitionMapper.toEntity(competitionDTO);
        
        // Sauvegarder
        Competition savedCompetition = competitionRepository.save(competition);
        
        // Retourner DTO
        return competitionMapper.toDto(savedCompetition);
    }

    @Override
    public CompetitionResponseDTO update(Long id, CompetitionRequestDTO competitionDTO) {
        // Vérifier que la compétition existe
        Competition existing = competitionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Compétition non trouvée avec l'id : " + id));
        
        // Règle métier : la date de fin doit être après la date de début
        if (competitionDTO.getDateFin() != null && 
            competitionDTO.getDateFin().isBefore(competitionDTO.getDateDebut())) {
            throw new BadRequestException("La date de fin doit être après la date de début");
        }
        
        // Mettre à jour les champs
        existing.setNom(competitionDTO.getNom());
        existing.setDiscipline(competitionDTO.getDiscipline());
        existing.setDateDebut(competitionDTO.getDateDebut());
        existing.setDateFin(competitionDTO.getDateFin());
        
        // Sauvegarder
        Competition updatedCompetition = competitionRepository.save(existing);
        
        // Retourner DTO
        return competitionMapper.toDto(updatedCompetition);
    }

    @Override
    public void delete(Long id) {
        if (!competitionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Compétition non trouvée avec l'id : " + id);
        }
        competitionRepository.deleteById(id);
    }
}
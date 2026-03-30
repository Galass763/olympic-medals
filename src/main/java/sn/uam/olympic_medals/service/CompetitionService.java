package sn.uam.olympic_medals.service;

import java.util.List;

import sn.uam.olympic_medals.dto.request.CompetitionRequestDTO;
import sn.uam.olympic_medals.dto.response.CompetitionResponseDTO;

public interface CompetitionService {
    List<CompetitionResponseDTO> findAll();
    CompetitionResponseDTO findById(Long id);
    CompetitionResponseDTO save(CompetitionRequestDTO competitionDTO);
    CompetitionResponseDTO update(Long id, CompetitionRequestDTO competitionDTO);
    void delete(Long id);
}
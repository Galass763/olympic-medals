package sn.uam.olympic_medals.service;

import java.util.List;

import sn.uam.olympic_medals.dto.request.MedailleRequestDTO;
import sn.uam.olympic_medals.dto.response.MedailleResponseDTO;

public interface MedailleService {
    List<MedailleResponseDTO> findAll();
    MedailleResponseDTO findById(Long id);
    List<MedailleResponseDTO> findByAthleteId(Long athleteId);
    List<MedailleResponseDTO> findByCompetitionId(Long competitionId);
    MedailleResponseDTO save(MedailleRequestDTO medailleDTO);
}
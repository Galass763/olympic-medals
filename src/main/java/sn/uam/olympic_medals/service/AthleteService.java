package sn.uam.olympic_medals.service;

import java.util.List;

import sn.uam.olympic_medals.dto.request.AthleteRequestDTO;
import sn.uam.olympic_medals.dto.response.AthleteResponseDTO;

public interface AthleteService {
    List<AthleteResponseDTO> findAll();
    AthleteResponseDTO findById(Long id);
    List<AthleteResponseDTO> findByPaysId(Long paysId);
    AthleteResponseDTO save(AthleteRequestDTO athleteDTO);
    AthleteResponseDTO update(Long id, AthleteRequestDTO athleteDTO);
    void delete(Long id);
}
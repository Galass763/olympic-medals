package sn.uam.olympic_medals.service;

import java.util.List;

import sn.uam.olympic_medals.dto.response.ClassementResponseDTO;

public interface ClassementService {
    List<ClassementResponseDTO> getClassement(String tri);
    ClassementResponseDTO getStatsPays(Long paysId);
}
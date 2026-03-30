
package sn.uam.olympic_medals.service;

import java.util.List;

import sn.uam.olympic_medals.dto.request.PaysRequestDTO;
import sn.uam.olympic_medals.dto.response.PaysResponseDTO;

public interface PaysService {
    List<PaysResponseDTO> findAll();
    PaysResponseDTO findById(Long id);
    PaysResponseDTO save(PaysRequestDTO paysDTO);
    PaysResponseDTO update(Long id, PaysRequestDTO paysDTO);
    void delete(Long id);
}
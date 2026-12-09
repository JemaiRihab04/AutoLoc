package tn.esprit.tpautoloc.service;

import tn.esprit.tpautoloc.web.dto.AgenceDTO;

import java.util.List;
import java.util.Optional;

public interface IAgenceService {
    AgenceDTO creer(AgenceDTO dto);
    AgenceDTO findById(Long id);
    List<AgenceDTO> findAll();


    Optional<AgenceDTO> findByVille(String ville);
    Optional<AgenceDTO> findByNomContaining(String nom);

    List<AgenceDTO> findAllByVille(String ville);
    List<AgenceDTO> findAllByNomContaining(String nom);
}
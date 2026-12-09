package tn.esprit.tpautoloc.service;

import tn.esprit.tpautoloc.web.dto.ChiffreAffaireAgenceDTO;
import tn.esprit.tpautoloc.web.dto.ContratDTO;

import java.time.LocalDate;
import java.util.List;

public interface IContratService {
    ContratDTO creer(ContratDTO dto);
    ContratDTO findById(Long id);
    List<ContratDTO> findAll();

    // --- Partie II : JPQL ---
    List<ChiffreAffaireAgenceDTO> chiffreAffaireParAgence();
    List<ContratDTO> trouverContratsAEcheanceProche(LocalDate aujourdhui, LocalDate dateLimite);
}
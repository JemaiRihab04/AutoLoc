package tn.esprit.tpautoloc.service;

import tn.esprit.tpautoloc.web.dto.PaiementDTO;

import java.time.LocalDate;
import java.util.List;

public interface IPaiementService {
    PaiementDTO creer(PaiementDTO dto);
    PaiementDTO findById(Long id);
    List<PaiementDTO> findAll();
    List<PaiementDTO> findByContrat(Long contratId);
    List<PaiementDTO> findByDatePaiementBetween(LocalDate debut, LocalDate fin);
}
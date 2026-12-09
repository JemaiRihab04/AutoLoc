package tn.esprit.tpautoloc.service;

import org.springframework.data.domain.Pageable;
import tn.esprit.tpautoloc.domain.enums.StatutReservation;
import tn.esprit.tpautoloc.web.dto.ReservationRequestDTO;
import tn.esprit.tpautoloc.web.dto.ReservationResponseDTO;
import tn.esprit.tpautoloc.web.dto.TopClientDTO;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    ReservationResponseDTO findById(Long id);
    List<ReservationResponseDTO> findAll();
    ReservationResponseDTO creer(ReservationRequestDTO dto);


    List<ReservationResponseDTO> findByStatut(StatutReservation statut);
    List<ReservationResponseDTO> findByDateDebutBetween(LocalDate debut, LocalDate fin);
    List<ReservationResponseDTO> findByVehiculeIdAndStatutNot(Long vehiculeId, StatutReservation statut);
    boolean existsByVehiculeIdAndStatut(Long vehiculeId, StatutReservation statut);
    List<ReservationResponseDTO> findByStatutAndAgenceId(StatutReservation statut, Long agenceId);


    List<TopClientDTO> topClients(Pageable pageable);
}
package tn.esprit.tpautoloc.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.domain.enums.StatutReservation;
import tn.esprit.tpautoloc.exception.ResourceNotFoundException;
import tn.esprit.tpautoloc.repository.IReservationRepository;
import tn.esprit.tpautoloc.service.IReservationService;
import tn.esprit.tpautoloc.web.dto.ReservationRequestDTO;
import tn.esprit.tpautoloc.web.dto.ReservationResponseDTO;
import tn.esprit.tpautoloc.web.dto.TopClientDTO;
import tn.esprit.tpautoloc.web.mapper.ReservationMapper;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Réservation introuvable", id));
        return reservationMapper.toDto(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    public ReservationResponseDTO creer(ReservationRequestDTO dto) {
        throw new UnsupportedOperationException("Création à implémenter avec ReservationFactory");
    }

    // ------------------- Partie I : Query Methods -------------------

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByStatut(StatutReservation statut) {
        return reservationRepository.findByStatut(statut).stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByDateDebutBetween(LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) {
            throw new IllegalArgumentException(
                    "La date de début doit être antérieure ou égale à la date de fin");
        }
        return reservationRepository.findByDateDebutBetween(debut, fin).stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByVehiculeIdAndStatutNot(Long vehiculeId, StatutReservation statut) {
        return reservationRepository.findByVehicule_IdVehiculeAndStatutNot(vehiculeId, statut).stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByVehiculeIdAndStatut(Long vehiculeId, StatutReservation statut) {
        return reservationRepository.existsByVehicule_IdVehiculeAndStatut(vehiculeId, statut);
    }
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findByStatutAndAgenceId(StatutReservation statut, Long agenceId) {
        return reservationRepository.findByStatutAndVehicule_Agence_IdAgence(statut, agenceId).stream()
                .map(reservationMapper::toDto)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<TopClientDTO> topClients(Pageable pageable) {
        return reservationRepository.topClients(pageable);
    }

}
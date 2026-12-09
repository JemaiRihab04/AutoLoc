package tn.esprit.tpautoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tpautoloc.domain.enums.StatutReservation;
import tn.esprit.tpautoloc.service.IReservationService;
import tn.esprit.tpautoloc.web.dto.ReservationRequestDTO;
import tn.esprit.tpautoloc.web.dto.ReservationResponseDTO;
import tn.esprit.tpautoloc.web.dto.TopClientDTO;
import tn.esprit.tpautoloc.web.validator.ReservationRequestValidator;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationRequestValidator reservationRequestValidator;

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponseDTO>> findAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @PostMapping
    public ResponseEntity<Object> creer(
            @Valid @RequestBody ReservationRequestDTO dto,
            BindingResult result) {

        reservationRequestValidator.validate(dto, result);

        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(
                    result.getFieldErrors().stream()
                            .map(error -> error.getField() + " : " + error.getDefaultMessage())
                            .toList());
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservationService.creer(dto));
    }



    @GetMapping("/recherche/statut")
    public ResponseEntity<List<ReservationResponseDTO>> findByStatut(
            @RequestParam StatutReservation statut) {
        return ResponseEntity.ok(reservationService.findByStatut(statut));
    }


    @GetMapping("/recherche/periode")
    public ResponseEntity<List<ReservationResponseDTO>> findByDateDebutBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(reservationService.findByDateDebutBetween(debut, fin));
    }


    @GetMapping("/recherche/vehicule-statut-different")
    public ResponseEntity<List<ReservationResponseDTO>> findByVehiculeAndStatutNot(
            @RequestParam Long vehiculeId,
            @RequestParam StatutReservation statut) {
        return ResponseEntity.ok(reservationService.findByVehiculeIdAndStatutNot(vehiculeId, statut));
    }


    @GetMapping("/recherche/vehicule-statut-existe")
    public ResponseEntity<Boolean> existsByVehiculeAndStatut(
            @RequestParam Long vehiculeId,
            @RequestParam StatutReservation statut) {
        return ResponseEntity.ok(reservationService.existsByVehiculeIdAndStatut(vehiculeId, statut));
    }
    // GET /reservations/recherche/statut-agence?statut=CONFIRMEE&agenceId=22
    @GetMapping("/recherche/statut-agence")
    public ResponseEntity<List<ReservationResponseDTO>> findByStatutAndAgence(
            @RequestParam StatutReservation statut,
            @RequestParam Long agenceId) {
        return ResponseEntity.ok(reservationService.findByStatutAndAgenceId(statut, agenceId));
    }



    // GET /reservations/top-clients?limit=5
    @GetMapping("/top-clients")
    public ResponseEntity<List<TopClientDTO>> topClients(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(reservationService.topClients(PageRequest.of(0, limit)));
    }
}
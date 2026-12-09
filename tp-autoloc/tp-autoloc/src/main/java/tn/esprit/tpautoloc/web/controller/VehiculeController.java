package tn.esprit.tpautoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tpautoloc.domain.enums.CategorieVehicule;
import tn.esprit.tpautoloc.domain.enums.StatutVehicule;
import tn.esprit.tpautoloc.service.IVehiculeService;
import tn.esprit.tpautoloc.web.dto.VehiculeDTO;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<VehiculeDTO> creer(@Valid @RequestBody VehiculeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.creer(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculeDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<VehiculeDTO>> findAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @PutMapping("/{vehiculeId}/agence/{agenceId}")
    public ResponseEntity<VehiculeDTO> affecter(@PathVariable Long vehiculeId,
                                                @PathVariable Long agenceId) {
        return ResponseEntity.ok(vehiculeService.affecterVehiculeAAgence(vehiculeId, agenceId));
    }

    @PutMapping("/{vehiculeId}/desaffecter")
    public ResponseEntity<VehiculeDTO> desaffecter(@PathVariable Long vehiculeId) {
        return ResponseEntity.ok(vehiculeService.desaffecterVehiculeDeAgence(vehiculeId));
    }



    @GetMapping("/ville")
    public ResponseEntity<List<VehiculeDTO>> findByAgenceVille(@RequestParam String ville) {
        return ResponseEntity.ok(vehiculeService.findByAgenceVille(ville));
    }

    @GetMapping("/statut")
    public ResponseEntity<Page<VehiculeDTO>> findByStatut(
            @RequestParam StatutVehicule statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(vehiculeService.findByStatut(statut, PageRequest.of(page, size)));
    }



    // GET /vehicules/disponibles?ville=Tunis&categorie=BERLINE&dateDebut=2026-12-01&dateFin=2026-12-05
    @GetMapping("/disponibles")
    public ResponseEntity<List<VehiculeDTO>> rechercherDisponibles(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return ResponseEntity.ok(
                vehiculeService.rechercherVehiculesDisponibles(ville, categorie, dateDebut, dateFin));
    }

    // GET /vehicules/a-liberer?aujourdhui=2026-12-02
    @GetMapping("/a-liberer")
    public ResponseEntity<List<VehiculeDTO>> aLiberer(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate aujourdhui) {
        return ResponseEntity.ok(vehiculeService.trouverVehiculesAReleaser(aujourdhui));
    }
}
package tn.esprit.tpautoloc.web.controller;

import jakarta.validation.Valid;                       // ← import ajouté
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpautoloc.service.IClientService;
import tn.esprit.tpautoloc.web.dto.ClientDTO;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @PostMapping
    public ResponseEntity<ClientDTO> creer(@Valid @RequestBody ClientDTO dto) {   // ← @Valid
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientService.creer(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }
    @GetMapping("/email")
    public ResponseEntity<ClientDTO> findByEmail(@RequestParam String email) {
        return ResponseEntity.ok(clientService.findByEmail(email));
    }

    @GetMapping("/permis")
    public ResponseEntity<ClientDTO> findByNumPermis(@RequestParam String numPermis) {
        return ResponseEntity.ok(clientService.findByNumPermis(numPermis));
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<ClientDTO>> findByNom(@RequestParam String nom) {
        return ResponseEntity.ok(clientService.findByNomContaining(nom));
    }

    @GetMapping("/existe")
    public ResponseEntity<Boolean> existsByEmail(@RequestParam String email) {
        return ResponseEntity.ok(clientService.existsByEmail(email));
    }
}
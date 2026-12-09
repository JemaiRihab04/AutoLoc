package tn.esprit.tpautoloc.service;

import tn.esprit.tpautoloc.web.dto.ClientDTO;
import java.util.List;

public interface IClientService {
    ClientDTO creer(ClientDTO dto);
    ClientDTO findById(Long id);
    List<ClientDTO> findAll();
    ClientDTO findByEmail(String email);
    ClientDTO findByNumPermis(String numPermis);
    List<ClientDTO> findByNomContaining(String nom);
    boolean existsByEmail(String email);
}
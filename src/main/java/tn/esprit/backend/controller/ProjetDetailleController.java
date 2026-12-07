package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.mapper.EntityMapper;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDTO addProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        return EntityMapper.toDTO(projetDetailleService.addProjetDetaille(EntityMapper.toEntity(dto)));
    }

    @PutMapping("/update")
    public ProjetDetailleDTO updateProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        return EntityMapper.toDTO(projetDetailleService.updateProjetDetaille(EntityMapper.toEntity(dto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDTO getProjetDetailleById(@PathVariable Long id) {
        return EntityMapper.toDTO(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return EntityMapper.toProjetDetailleDTOs(projetDetailleService.getAllProjetsDetailles());
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return EntityMapper.toProjetDetailleDTOs(projetDetailleService.getProjetDetaillesByProjet(projetId));
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDTO assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return EntityMapper.toDTO(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}

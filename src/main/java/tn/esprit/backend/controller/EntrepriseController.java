package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.mapper.EntityMapper;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDTO addEntreprise(@RequestBody EntrepriseDTO dto) {
        return EntityMapper.toDTO(entrepriseService.addEntreprise(EntityMapper.toEntity(dto)));
    }

    @PutMapping("/update")
    public EntrepriseDTO updateEntreprise(@RequestBody EntrepriseDTO dto) {
        return EntityMapper.toDTO(entrepriseService.updateEntreprise(EntityMapper.toEntity(dto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return EntityMapper.toDTO(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return EntityMapper.toEntrepriseDTOs(entrepriseService.getAllEntreprises());
    }
}

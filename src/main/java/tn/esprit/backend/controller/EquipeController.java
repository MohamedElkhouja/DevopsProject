package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.mapper.EntityMapper;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO dto) {
        return EntityMapper.toDTO(equipeService.addEquipe(EntityMapper.toEntity(dto)));
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO dto) {
        return EntityMapper.toDTO(equipeService.updateEquipe(EntityMapper.toEntity(dto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return EntityMapper.toDTO(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return EntityMapper.toEquipeDTOs(equipeService.getAllEquipes());
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return EntityMapper.toEquipeDTOs(equipeService.getEquipesByEntreprise(entrepriseId));
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return EntityMapper.toDTO(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return EntityMapper.toDTO(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}

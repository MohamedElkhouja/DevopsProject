package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.mapper.EntityMapper;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDTO addProjet(@RequestBody ProjetDTO dto) {
        return EntityMapper.toDTO(projetService.addProjet(EntityMapper.toEntity(dto)));
    }

    @PutMapping("/update")
    public ProjetDTO updateProjet(@RequestBody ProjetDTO dto) {
        return EntityMapper.toDTO(projetService.updateProjet(EntityMapper.toEntity(dto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDTO getProjetById(@PathVariable Long id) {
        return EntityMapper.toDTO(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetDTO> getAllProjets() {
        return EntityMapper.toProjetDTOs(projetService.getAllProjets());
    }
}

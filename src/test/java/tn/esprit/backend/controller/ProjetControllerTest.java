package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock IProjetService service;
    @InjectMocks ProjetController controller;

    @Test
    void allEndpoints() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("Sujet");
        when(service.addProjet(any())).thenReturn(p);
        when(service.updateProjet(any())).thenReturn(p);
        when(service.getProjetById(1L)).thenReturn(p);
        when(service.getAllProjets()).thenReturn(List.of(p));

        ProjetDTO dto = new ProjetDTO(1L, "Sujet");
        assertEquals("Sujet", controller.addProjet(dto).sujet());
        assertEquals("Sujet", controller.updateProjet(dto).sujet());
        assertEquals(1L, controller.getProjetById(1L).id());
        assertEquals(1, controller.getAllProjets().size());
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }
}

package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock IEquipeService service;
    @InjectMocks EquipeController controller;

    @Test
    void allEndpoints() {
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("T");
        when(service.addEquipe(any())).thenReturn(e);
        when(service.updateEquipe(any())).thenReturn(e);
        when(service.getEquipeById(1L)).thenReturn(e);
        when(service.getAllEquipes()).thenReturn(List.of(e));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(e));
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        EquipeDTO dto = new EquipeDTO(1L, "T", "Java", null);
        assertEquals("T", controller.addEquipe(dto).nom());
        assertEquals("T", controller.updateEquipe(dto).nom());
        assertEquals(1L, controller.getEquipeById(1L).id());
        assertEquals(1, controller.getAllEquipes().size());
        assertEquals(1, controller.getEquipesByEntreprise(2L).size());
        assertNotNull(controller.assignEquipeToEntreprise(1L, 2L));
        assertNotNull(controller.assignEquipeToProjet(1L, 3L));
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }
}

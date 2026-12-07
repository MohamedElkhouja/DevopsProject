package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock IProjetDetailleService service;
    @InjectMocks ProjetDetailleController controller;

    @Test
    void allEndpoints() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        pd.setDescription("desc");
        when(service.addProjetDetaille(any())).thenReturn(pd);
        when(service.updateProjetDetaille(any())).thenReturn(pd);
        when(service.getProjetDetailleById(1L)).thenReturn(pd);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(pd));
        when(service.getProjetDetaillesByProjet(2L)).thenReturn(List.of(pd));
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(pd);

        ProjetDetailleDTO dto = new ProjetDetailleDTO(1L, "desc", "Java", 10.0, LocalDate.now(), null);
        assertEquals("desc", controller.addProjetDetaille(dto).description());
        assertEquals("desc", controller.updateProjetDetaille(dto).description());
        assertEquals(1L, controller.getProjetDetailleById(1L).id());
        assertEquals(1, controller.getAllProjetsDetailles().size());
        assertEquals(1, controller.getProjetDetaillesByProjet(2L).size());
        assertNotNull(controller.assignProjetDetailleToProjet(1L, 2L));
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
}

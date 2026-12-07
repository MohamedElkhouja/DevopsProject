package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock IEntrepriseService service;
    @InjectMocks EntrepriseController controller;

    @Test
    void allEndpoints() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Acme");
        when(service.addEntreprise(any())).thenReturn(e);
        when(service.updateEntreprise(any())).thenReturn(e);
        when(service.getEntrepriseById(1L)).thenReturn(e);
        when(service.getAllEntreprises()).thenReturn(List.of(e));

        EntrepriseDTO dto = new EntrepriseDTO(1L, "Acme", "Tunis");
        assertEquals("Acme", controller.addEntreprise(dto).nom());
        assertEquals("Acme", controller.updateEntreprise(dto).nom());
        assertEquals(1L, controller.getEntrepriseById(1L).id());
        assertEquals(1, controller.getAllEntreprises().size());
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }
}

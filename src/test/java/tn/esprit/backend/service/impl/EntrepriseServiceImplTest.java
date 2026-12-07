package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock EntrepriseRepository repository;
    @InjectMocks EntrepriseServiceImpl service;

    @Test
    void crud() {
        Entreprise e = new Entreprise();
        when(repository.save(e)).thenReturn(e);
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        when(repository.findAll()).thenReturn(List.of(e));

        assertSame(e, service.addEntreprise(e));
        assertSame(e, service.updateEntreprise(e));
        assertSame(e, service.getEntrepriseById(1L));
        assertEquals(1, service.getAllEntreprises().size());
        service.deleteEntreprise(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getById_notFound_returnsNull() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(9L));
    }
}

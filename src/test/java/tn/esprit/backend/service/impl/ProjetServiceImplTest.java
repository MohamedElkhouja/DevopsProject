package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock ProjetRepository repository;
    @InjectMocks ProjetServiceImpl service;

    @Test
    void crud() {
        Projet p = new Projet();
        when(repository.save(p)).thenReturn(p);
        when(repository.findById(1L)).thenReturn(Optional.of(p));
        when(repository.findAll()).thenReturn(List.of(p));

        assertSame(p, service.addProjet(p));
        assertSame(p, service.updateProjet(p));
        assertSame(p, service.getProjetById(1L));
        assertEquals(1, service.getAllProjets().size());
        service.deleteProjet(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getById_notFound_returnsNull() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetById(9L));
    }
}

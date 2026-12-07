package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock ProjetDetailleRepository projetDetailleRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetDetailleServiceImpl service;

    @Test
    void crud() {
        ProjetDetaille pd = new ProjetDetaille();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetDetailleRepository.findAll()).thenReturn(List.of(pd));
        when(projetDetailleRepository.findByProjetId(2L)).thenReturn(List.of(pd));

        assertSame(pd, service.addProjetDetaille(pd));
        assertSame(pd, service.updateProjetDetaille(pd));
        assertSame(pd, service.getProjetDetailleById(1L));
        assertEquals(1, service.getAllProjetsDetailles().size());
        assertEquals(1, service.getProjetDetaillesByProjet(2L).size());
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getById_notFound_returnsNull() {
        when(projetDetailleRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetDetailleById(9L));
    }

    @Test
    void assignToProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet p = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        assertSame(p, service.assignProjetDetailleToProjet(1L, 2L).getProjet());
    }
}

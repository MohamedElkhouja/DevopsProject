package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl service;

    @Test
    void crud() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(equipeRepository.findAll()).thenReturn(List.of(e));
        when(equipeRepository.findByEntrepriseId(2L)).thenReturn(List.of(e));

        assertSame(e, service.addEquipe(e));
        assertSame(e, service.updateEquipe(e));
        assertSame(e, service.getEquipeById(1L));
        assertEquals(1, service.getAllEquipes().size());
        assertEquals(1, service.getEquipesByEntreprise(2L).size());
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getById_notFound_returnsNull() {
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEquipeById(9L));
    }

    @Test
    void assignToEntreprise() {
        Equipe e = new Equipe();
        Entreprise ent = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(e)).thenReturn(e);

        assertSame(ent, service.assignEquipeToEntreprise(1L, 2L).getEntreprise());
    }

    @Test
    void assignToProjet() {
        Equipe e = new Equipe();
        Projet p = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(e)).thenReturn(e);

        assertTrue(service.assignEquipeToProjet(1L, 3L).getProjets().contains(p));
    }
}

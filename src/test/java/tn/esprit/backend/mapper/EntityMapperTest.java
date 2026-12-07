package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.*;
import tn.esprit.backend.entity.*;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EntityMapperTest {

    @Test
    void entreprise_roundTrip() {
        Entreprise e = EntityMapper.toEntity(new EntrepriseDTO(1L, "Acme", "Tunis"));
        EntrepriseDTO dto = EntityMapper.toDTO(e);
        assertEquals(1L, dto.id());
        assertEquals("Acme", dto.nom());
        assertEquals("Tunis", dto.adresse());
        assertEquals(1, EntityMapper.toEntrepriseDTOs(List.of(e)).size());
        assertNull(EntityMapper.toDTO((Entreprise) null));
    }

    @Test
    void projet_roundTrip() {
        Projet p = EntityMapper.toEntity(new ProjetDTO(1L, "Sujet"));
        ProjetDTO dto = EntityMapper.toDTO(p);
        assertEquals(1L, dto.id());
        assertEquals("Sujet", dto.sujet());
        assertEquals(1, EntityMapper.toProjetDTOs(List.of(p)).size());
        assertNull(EntityMapper.toDTO((Projet) null));
    }

    @Test
    void equipe_withEntreprise() {
        Equipe e = EntityMapper.toEntity(new EquipeDTO(1L, "T", "Java", 5L));
        assertEquals(5L, e.getEntreprise().getId());
        EquipeDTO dto = EntityMapper.toDTO(e);
        assertEquals("T", dto.nom());
        assertEquals("Java", dto.specialite());
        assertEquals(5L, dto.entrepriseId());
    }

    @Test
    void equipe_withoutEntreprise() {
        Equipe e = EntityMapper.toEntity(new EquipeDTO(2L, "T2", "Go", null));
        assertNull(e.getEntreprise());
        assertNull(EntityMapper.toDTO(e).entrepriseId());
        assertEquals(1, EntityMapper.toEquipeDTOs(List.of(e)).size());
        assertNull(EntityMapper.toDTO((Equipe) null));
    }

    @Test
    void projetDetaille_withProjet() {
        LocalDate date = LocalDate.of(2026, 1, 1);
        ProjetDetaille p = EntityMapper.toEntity(
                new ProjetDetailleDTO(1L, "desc", "Java", 100.0, date, 3L));
        assertEquals(3L, p.getProjet().getId());
        ProjetDetailleDTO dto = EntityMapper.toDTO(p);
        assertEquals("desc", dto.description());
        assertEquals("Java", dto.technologie());
        assertEquals(100.0, dto.coutProvisoire());
        assertEquals(date, dto.dateDebut());
        assertEquals(3L, dto.projetId());
    }

    @Test
    void projetDetaille_withoutProjet() {
        ProjetDetaille p = EntityMapper.toEntity(
                new ProjetDetailleDTO(2L, "d", "t", 1.0, LocalDate.now(), null));
        assertNull(p.getProjet());
        assertNull(EntityMapper.toDTO(p).projetId());
        assertEquals(1, EntityMapper.toProjetDetailleDTOs(List.of(p)).size());
        assertNull(EntityMapper.toDTO((ProjetDetaille) null));
    }
}

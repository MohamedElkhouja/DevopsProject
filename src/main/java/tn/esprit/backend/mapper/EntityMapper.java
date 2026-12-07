package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.*;
import tn.esprit.backend.entity.*;

import java.util.List;

public final class EntityMapper {

    private EntityMapper() {
    }

    // ---------- Entreprise ----------
    public static EntrepriseDTO toDTO(Entreprise e) {
        return e == null ? null : new EntrepriseDTO(e.getId(), e.getNom(), e.getAdresse());
    }

    public static Entreprise toEntity(EntrepriseDTO d) {
        Entreprise e = new Entreprise();
        e.setId(d.id());
        e.setNom(d.nom());
        e.setAdresse(d.adresse());
        return e;
    }

    // ---------- Projet ----------
    public static ProjetDTO toDTO(Projet p) {
        return p == null ? null : new ProjetDTO(p.getId(), p.getSujet());
    }

    public static Projet toEntity(ProjetDTO d) {
        Projet p = new Projet();
        p.setId(d.id());
        p.setSujet(d.sujet());
        return p;
    }

    // ---------- Equipe ----------
    public static EquipeDTO toDTO(Equipe e) {
        if (e == null) {
            return null;
        }
        Long entrepriseId = e.getEntreprise() == null ? null : e.getEntreprise().getId();
        return new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(), entrepriseId);
    }

    public static Equipe toEntity(EquipeDTO d) {
        Equipe e = new Equipe();
        e.setId(d.id());
        e.setNom(d.nom());
        e.setSpecialite(d.specialite());
        if (d.entrepriseId() != null) {
            Entreprise ref = new Entreprise();
            ref.setId(d.entrepriseId());
            e.setEntreprise(ref);
        }
        return e;
    }

    // ---------- ProjetDetaille ----------
    public static ProjetDetailleDTO toDTO(ProjetDetaille p) {
        if (p == null) {
            return null;
        }
        Long projetId = p.getProjet() == null ? null : p.getProjet().getId();
        return new ProjetDetailleDTO(p.getId(), p.getDescription(), p.getTechnologie(),
                p.getCoutProvisoire(), p.getDateDebut(), projetId);
    }

    public static ProjetDetaille toEntity(ProjetDetailleDTO d) {
        ProjetDetaille p = new ProjetDetaille();
        p.setId(d.id());
        p.setDescription(d.description());
        p.setTechnologie(d.technologie());
        p.setCoutProvisoire(d.coutProvisoire());
        p.setDateDebut(d.dateDebut());
        if (d.projetId() != null) {
            Projet ref = new Projet();
            ref.setId(d.projetId());
            p.setProjet(ref);
        }
        return p;
    }

    // ---------- Lists ----------
    public static List<EntrepriseDTO> toEntrepriseDTOs(List<Entreprise> list) {
        return list.stream().map(EntityMapper::toDTO).toList();
    }

    public static List<ProjetDTO> toProjetDTOs(List<Projet> list) {
        return list.stream().map(EntityMapper::toDTO).toList();
    }

    public static List<EquipeDTO> toEquipeDTOs(List<Equipe> list) {
        return list.stream().map(EntityMapper::toDTO).toList();
    }

    public static List<ProjetDetailleDTO> toProjetDetailleDTOs(List<ProjetDetaille> list) {
        return list.stream().map(EntityMapper::toDTO).toList();
    }
}

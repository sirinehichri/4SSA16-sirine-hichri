package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

public final class ProjetMapper {

    private ProjetMapper() { }

    public static ProjetDTO toDTO(Projet p) {
        return new ProjetDTO(p.getId(), p.getSujet());
    }

    public static Projet toEntity(ProjetDTO dto) {
        Projet p = new Projet();
        p.setId(dto.id());
        p.setSujet(dto.sujet());
        return p;
    }

    public static ProjetDetailleDTO toDTO(ProjetDetaille d) {
        Long projetId = d.getProjet() != null ? d.getProjet().getId() : null;
        return new ProjetDetailleDTO(d.getId(), d.getDescription(),
                d.getTechnologie(), d.getCoutProvisoire(),
                d.getDateDebut(), projetId);
    }

    public static ProjetDetaille toEntity(ProjetDetailleDTO dto) {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(dto.id());
        d.setDescription(dto.description());
        d.setTechnologie(dto.technologie());
        d.setCoutProvisoire(dto.coutProvisoire());
        d.setDateDebut(dto.dateDebut());
        if (dto.projetId() != null) {
            Projet p = new Projet();
            p.setId(dto.projetId());
            d.setProjet(p);
        }
        return d;
    }
}

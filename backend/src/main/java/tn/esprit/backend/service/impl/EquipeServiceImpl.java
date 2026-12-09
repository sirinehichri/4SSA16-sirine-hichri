package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IEquipeService;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    EquipeRepository equipeRepository;
    EntrepriseRepository entrepriseRepository;
    ProjetRepository projetRepository;

    private EquipeDTO toDTO(Equipe e) {
        if (e == null) {
            return null;
        }
        List<Long> projetIds = new ArrayList<>();
        if (e.getProjets() != null) {
            for (Projet p : e.getProjets()) {
                projetIds.add(p.getId());
            }
        }
        Long entrepriseId = e.getEntreprise() != null ? e.getEntreprise().getId() : null;
        return new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(), entrepriseId, projetIds);
    }

    private Equipe toEntity(EquipeDTO d) {
        Equipe e = new Equipe();
        e.setId(d.getId());
        e.setNom(d.getNom());
        e.setSpecialite(d.getSpecialite());
        if (d.getEntrepriseId() != null) {
            e.setEntreprise(entrepriseRepository.findById(d.getEntrepriseId()).orElse(null));
        }
        if (d.getProjetIds() != null) {
            e.setProjets(new ArrayList<>(projetRepository.findAllById(d.getProjetIds())));
        }
        return e;
    }

    private List<EquipeDTO> toDTOList(List<Equipe> equipes) {
        List<EquipeDTO> result = new ArrayList<>();
        for (Equipe e : equipes) {
            result.add(toDTO(e));
        }
        return result;
    }

    @Override
    public EquipeDTO addEquipe(EquipeDTO equipe) {
        return toDTO(equipeRepository.save(toEntity(equipe)));
    }

    @Override
    public EquipeDTO updateEquipe(EquipeDTO equipe) {
        return toDTO(equipeRepository.save(toEntity(equipe)));
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

    @Override
    public EquipeDTO getEquipeById(Long id) {
        return toDTO(equipeRepository.findById(id).orElse(null));
    }

    @Override
    public List<EquipeDTO> getAllEquipes() {
        return toDTOList(equipeRepository.findAll());
    }

    @Override
    public List<EquipeDTO> getEquipesByEntreprise(Long entrepriseId) {
        return toDTOList(equipeRepository.findByEntrepriseId(entrepriseId));
    }

    @Override
    public EquipeDTO assignEquipeToEntreprise(Long equipeId, Long entrepriseId) {
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId).orElse(null);
        equipe.setEntreprise(entreprise);
        return toDTO(equipeRepository.save(equipe));
    }

    @Override
    public EquipeDTO assignEquipeToProjet(Long equipeId, Long projetId) {
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);
        Projet projet = projetRepository.findById(projetId).orElse(null);
        equipe.getProjets().add(projet);
        return toDTO(equipeRepository.save(equipe));
    }
}

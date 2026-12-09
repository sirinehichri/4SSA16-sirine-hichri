
package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@Service
@AllArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    @Override
    public EntrepriseDTO addEntreprise(EntrepriseDTO dto) {

        Entreprise entreprise = new Entreprise();
        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());

        Entreprise saved = entrepriseRepository.save(entreprise);

        return convertToDTO(saved);
    }

    @Override
    public EntrepriseDTO updateEntreprise(EntrepriseDTO dto) {

        if (dto.getId() == null) {
            throw new IllegalArgumentException("L'identifiant est obligatoire");
        }

        Entreprise entreprise = entrepriseRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Entreprise introuvable : " + dto.getId()
                ));

        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());

        Entreprise updated = entrepriseRepository.save(entreprise);

        return convertToDTO(updated);
    }

    @Override
    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    @Override
    public EntrepriseDTO getEntrepriseById(Long id) {

        return entrepriseRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public List<EntrepriseDTO> getAllEntreprises() {

        return entrepriseRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private EntrepriseDTO convertToDTO(Entreprise entreprise) {

        return new EntrepriseDTO(
                entreprise.getId(),
                entreprise.getNom(),
                entreprise.getAdresse()
        );
    } 
}

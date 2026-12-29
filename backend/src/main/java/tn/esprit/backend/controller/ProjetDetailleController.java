package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.mapper.ProjetMapper;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://192.168.33.10:4200"})
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ResponseEntity<ProjetDetailleDTO> addProjetDetaille(
            @RequestBody ProjetDetailleDTO dto) {
        var saved = projetDetailleService.addProjetDetaille(ProjetMapper.toEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(ProjetMapper.toDTO(saved));
    }

    @PutMapping("/update")
    public ResponseEntity<ProjetDetailleDTO> updateProjetDetaille(
            @RequestBody ProjetDetailleDTO dto) {
        var updated = projetDetailleService.updateProjetDetaille(ProjetMapper.toEntity(dto));
        return ResponseEntity.ok(ProjetMapper.toDTO(updated));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProjetDetailleDTO> getProjetDetailleById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ProjetMapper.toDTO(projetDetailleService.getProjetDetailleById(id)));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProjetDetailleDTO>> getAllProjetsDetailles() {
        return ResponseEntity.ok(
                projetDetailleService.getAllProjetsDetailles()
                        .stream().map(ProjetMapper::toDTO).toList());
    }

    @GetMapping("/by-projet/{projetId}")
    public ResponseEntity<List<ProjetDetailleDTO>> getProjetDetaillesByProjet(
            @PathVariable Long projetId) {
        return ResponseEntity.ok(
                projetDetailleService.getProjetDetaillesByProjet(projetId)
                        .stream().map(ProjetMapper::toDTO).toList());
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ResponseEntity<ProjetDetailleDTO> assignProjetDetailleToProjet(
            @PathVariable Long projetDetailleId,
            @PathVariable Long projetId) {
        return ResponseEntity.ok(ProjetMapper.toDTO(
                projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId)));
    }
}

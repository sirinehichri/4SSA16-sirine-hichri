package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.mapper.ProjetMapper;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://192.168.33.10:4200"})
public class ProjetController {

    private final IProjetService projetService;

    @PostMapping("/add")
    public ResponseEntity<ProjetDTO> addProjet(@RequestBody ProjetDTO dto) {
        var saved = projetService.addProjet(ProjetMapper.toEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(ProjetMapper.toDTO(saved));
    }

    @PutMapping("/update")
    public ResponseEntity<ProjetDTO> updateProjet(@RequestBody ProjetDTO dto) {
        var updated = projetService.updateProjet(ProjetMapper.toEntity(dto));
        return ResponseEntity.ok(ProjetMapper.toDTO(updated));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProjetDTO> getProjetById(@PathVariable Long id) {
        return ResponseEntity.ok(ProjetMapper.toDTO(projetService.getProjetById(id)));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProjetDTO>> getAllProjets() {
        return ResponseEntity.ok(
                projetService.getAllProjets().stream().map(ProjetMapper::toDTO).toList());
    }
}

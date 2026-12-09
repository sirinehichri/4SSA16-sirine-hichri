
package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EquipeController {

    private final IEquipeService equipeService;

    @PostMapping("/add")
    public ResponseEntity<Equipe> addEquipe(@RequestBody Equipe equipe) {
        Equipe saved = equipeService.addEquipe(equipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/update")
    public ResponseEntity<Equipe> updateEquipe(@RequestBody Equipe equipe) {
        return ResponseEntity.ok(equipeService.updateEquipe(equipe));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Equipe> getEquipeById(@PathVariable Long id) {
        return ResponseEntity.ok(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Equipe>> getAllEquipes() {
        return ResponseEntity.ok(equipeService.getAllEquipes());
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public ResponseEntity<List<Equipe>> getEquipesByEntreprise(
            @PathVariable Long entrepriseId) {
        return ResponseEntity.ok(
                equipeService.getEquipesByEntreprise(entrepriseId)
        );
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public ResponseEntity<Equipe> assignEquipeToEntreprise(
            @PathVariable Long equipeId,
            @PathVariable Long entrepriseId) {
        return ResponseEntity.ok(
                equipeService.assignEquipeToEntreprise(equipeId, entrepriseId)
        );
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public ResponseEntity<Equipe> assignEquipeToProjet(
            @PathVariable Long equipeId,
            @PathVariable Long projetId) {
        return ResponseEntity.ok(
                equipeService.assignEquipeToProjet(equipeId, projetId)
        );
    }
}

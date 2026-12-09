
package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ResponseEntity<ProjetDetaille> addProjetDetaille(
            @RequestBody ProjetDetaille projetDetaille) {

        ProjetDetaille saved =
                projetDetailleService.addProjetDetaille(projetDetaille);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/update")
    public ResponseEntity<ProjetDetaille> updateProjetDetaille(
            @RequestBody ProjetDetaille projetDetaille) {

        return ResponseEntity.ok(
                projetDetailleService.updateProjetDetaille(projetDetaille)
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProjetDetaille> getProjetDetailleById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                projetDetailleService.getProjetDetailleById(id)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProjetDetaille>> getAllProjetsDetailles() {
        return ResponseEntity.ok(
                projetDetailleService.getAllProjetsDetailles()
        );
    }

    @GetMapping("/by-projet/{projetId}")
    public ResponseEntity<List<ProjetDetaille>> getProjetDetaillesByProjet(
            @PathVariable Long projetId) {

        return ResponseEntity.ok(
                projetDetailleService.getProjetDetaillesByProjet(projetId)
        );
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ResponseEntity<ProjetDetaille> assignProjetDetailleToProjet(
            @PathVariable Long projetDetailleId,
            @PathVariable Long projetId) {

        return ResponseEntity.ok(
                projetDetailleService.assignProjetDetailleToProjet(
                        projetDetailleId, projetId
                )
        );
    }
}

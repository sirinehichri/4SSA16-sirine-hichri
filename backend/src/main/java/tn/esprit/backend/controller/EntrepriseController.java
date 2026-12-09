
package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EntrepriseController {

    private final IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public ResponseEntity<Entreprise> addEntreprise(
            @RequestBody Entreprise entreprise) {

        Entreprise saved = entrepriseService.addEntreprise(entreprise);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/update")
    public ResponseEntity<Entreprise> updateEntreprise(
            @RequestBody Entreprise entreprise) {

        return ResponseEntity.ok(
                entrepriseService.updateEntreprise(entreprise)
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEntreprise(@PathVariable Long id) {

        entrepriseService.deleteEntreprise(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Entreprise> getEntrepriseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                entrepriseService.getEntrepriseById(id)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<Entreprise>> getAllEntreprises() {

        return ResponseEntity.ok(
                entrepriseService.getAllEntreprises()
        );
    }
}

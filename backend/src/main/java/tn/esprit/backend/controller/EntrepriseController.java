
package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://192.168.33.10:4200"})
public class EntrepriseController {

    private final IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public ResponseEntity<EntrepriseDTO> addEntreprise(
            @RequestBody EntrepriseDTO entreprise) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(entrepriseService.addEntreprise(entreprise));
    }

    @PutMapping("/update")
    public ResponseEntity<EntrepriseDTO> updateEntreprise(
            @RequestBody EntrepriseDTO entreprise) {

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
    public ResponseEntity<EntrepriseDTO> getEntrepriseById(
            @PathVariable Long id) {

        EntrepriseDTO entreprise = entrepriseService.getEntrepriseById(id);

        if (entreprise == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(entreprise);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EntrepriseDTO>> getAllEntreprises() {

        return ResponseEntity.ok(entrepriseService.getAllEntreprises());
    }
}

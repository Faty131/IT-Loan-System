package ma.chaima.msmateriel.Web;

import lombok.RequiredArgsConstructor;
import ma.chaima.msmateriel.DTOs.CreateMaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielResponseDTO;
import ma.chaima.msmateriel.Enums.EtatMateriel;
import ma.chaima.msmateriel.Services.MaterielService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materiel")
@RequiredArgsConstructor
public class MaterielController {

    private final MaterielService materielService;

    @PostMapping
    public ResponseEntity<MaterielResponseDTO> createMateriel(@Validated @RequestBody CreateMaterielRequestDTO dto) {
        MaterielResponseDTO created = materielService.createMateriel(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaterielResponseDTO> getMateriel(@PathVariable Long id) {
        MaterielResponseDTO materiel = materielService.getMaterielById(id);
        return ResponseEntity.ok(materiel);
    }

    @GetMapping
    public ResponseEntity<List<MaterielResponseDTO>> getAllMateriels() {
        List<MaterielResponseDTO> materiels = materielService.getAllMateriels();
        return ResponseEntity.ok(materiels);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaterielResponseDTO> updateMateriel(@PathVariable Long id,
                                                              @Validated @RequestBody MaterielRequestDTO dto) {
        // Pas besoin de dto.setId(id), le service utilise l'ID passé en paramètre
        MaterielResponseDTO updated = materielService.updateMateriel(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMateriel(@PathVariable Long id) {
        materielService.deleteMateriel(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/etat/{etat}")
    public ResponseEntity<List<MaterielResponseDTO>> getMaterielsByEtat(@PathVariable EtatMateriel etat) {
        List<MaterielResponseDTO> materiels = materielService.getMaterielsByEtat(etat);
        return ResponseEntity.ok(materiels);
    }

    @GetMapping("/numero-serie/{numeroSerie}")
    public ResponseEntity<MaterielResponseDTO> getMaterielByNumeroSerie(@PathVariable String numeroSerie) {
        // Correction: Appel de la bonne méthode du service
        MaterielResponseDTO materiel = materielService.getMaterielByNumeroSerie(numeroSerie);
        return ResponseEntity.ok(materiel);
    }

    @PatchMapping("/{id}/etat/{nouvelEtat}")
    public ResponseEntity<MaterielResponseDTO> updateEtatMateriel(@PathVariable Long id,
                                                                  @PathVariable EtatMateriel nouvelEtat) {
        MaterielResponseDTO updated = materielService.updateEtatMateriel(id, nouvelEtat);
        return ResponseEntity.ok(updated);
    }
}
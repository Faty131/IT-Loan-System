package ma.chaima.msemploye.Web;

import ma.chaima.msemploye.DTOs.EmprunteurRequestDTO;
import ma.chaima.msemploye.DTOs.EmprunteurResponseDTO;
import ma.chaima.msemploye.Services.EmprunteurService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;

@RestController
@RequestMapping("/api/emprunteurs")
public class EmprunteurController {
    private final EmprunteurService emprunteurService;


    public EmprunteurController(EmprunteurService emprunteurService) {
        this.emprunteurService = emprunteurService;
    }

    @PostMapping
    public ResponseEntity<EmprunteurResponseDTO> createEmprunteur(@RequestBody EmprunteurRequestDTO dto) {
        return new ResponseEntity<>(emprunteurService.createEmprunteur(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprunteurResponseDTO> getEmprunteur(@PathVariable Long id) {
        return ResponseEntity.ok(emprunteurService.getEmprunteurById(id));
    }

    @GetMapping
    public ResponseEntity<List<EmprunteurResponseDTO>> getAllEmprunteurs() {
        return ResponseEntity.ok(emprunteurService.getAllEmprunteurs());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmprunteur(@PathVariable Long id) {
        emprunteurService.deleteEmprunteur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<EmprunteurResponseDTO>> getEmprunteursPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(emprunteurService.getAllEmprunteursPage((Pageable) PageRequest.of(page, size)));
    }
}
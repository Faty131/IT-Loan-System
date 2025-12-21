package ma.chaima.msprets.Web;

import ma.chaima.msprets.DTOs.PretRequestDTO;
import ma.chaima.msprets.DTOs.PretResponseDTO;
import ma.chaima.msprets.Services.PretService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prets")
public class PretController {

    private final PretService pretService;

    public PretController(PretService pretService) {
        this.pretService = pretService;
    }

    @PostMapping
    public ResponseEntity<PretResponseDTO> createPret(@RequestBody PretRequestDTO dto) {
        PretResponseDTO nouveauPret = pretService.creerPret(dto);
        return new ResponseEntity<>(nouveauPret, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PretResponseDTO> getPret(@PathVariable Long id) {
        PretResponseDTO pret = pretService.getPretById(id);
        return ResponseEntity.ok(pret);
    }

    @GetMapping
    public ResponseEntity<List<PretResponseDTO>> getAllPrets() {
        List<PretResponseDTO> prets = pretService.getAllPrets();
        return ResponseEntity.ok(prets);
    }

    @GetMapping("/emprunteur/{emprunteurId}")
    public ResponseEntity<List<PretResponseDTO>> getPretsByEmprunteur(@PathVariable Long emprunteurId) {
        List<PretResponseDTO> prets = pretService.getPretsByEmprunteur(emprunteurId);
        return ResponseEntity.ok(prets);
    }
}
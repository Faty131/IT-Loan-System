package ma.chaima.msemploye.Services;

import ma.chaima.msemploye.DTOs.EmprunteurRequestDTO;
import ma.chaima.msemploye.DTOs.EmprunteurResponseDTO;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;
import java.util.List;

public interface EmprunteurService {
    EmprunteurResponseDTO createEmprunteur(EmprunteurRequestDTO dto);

    EmprunteurResponseDTO getEmprunteurById(Long id);


    List<EmprunteurResponseDTO> getAllEmprunteurs();

    Page<EmprunteurResponseDTO> getAllEmprunteursPage(Pageable pageable);

    void deleteEmprunteur(Long id);


}

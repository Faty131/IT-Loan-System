package ma.msprets.Services;

import ma.msprets.DTOs.PretRequestDTO;
import ma.msprets.DTOs.PretResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface PretService {
    PretResponseDTO creerPret(PretRequestDTO dto);
    PretResponseDTO getPretById(Long id);
    List<PretResponseDTO> getAllPrets();
    List<PretResponseDTO> getPretsByEmprunteur(Long emprunteurId);
}

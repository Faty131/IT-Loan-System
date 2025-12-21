package ma.chaima.msmateriel.Services;

import ma.chaima.msmateriel.DTOs.MaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielResponseDTO;
import ma.chaima.msmateriel.Enums.EtatMateriel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MaterielService {
    MaterielResponseDTO createMateriel(MaterielRequestDTO dto);

    MaterielResponseDTO getMaterielById(Long id);

    List<MaterielResponseDTO> getAllMateriels();

    MaterielResponseDTO updateMateriel(Long id, MaterielRequestDTO dto);

    void deleteMateriel(Long id);

    List<MaterielResponseDTO> getMaterielsByEtat(EtatMateriel etat);

    MaterielResponseDTO getMaterielByNumeroSerie(String numeroSerie);

    MaterielResponseDTO updateEtatMateriel(Long id, EtatMateriel nouvelEtat);

    Page<MaterielResponseDTO> getAllMaterielsPage(Pageable pageable);
}
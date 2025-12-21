package ma.chaima.msemploye.Services;

import ma.chaima.msemploye.DTOs.EmprunteurRequestDTO;
import ma.chaima.msemploye.DTOs.EmprunteurResponseDTO;
import ma.chaima.msemploye.Entities.Emprunteur;
import ma.chaima.msemploye.Exceptions.DuplicateResourceException;
import ma.chaima.msemploye.Exceptions.NotFoundException;
import ma.chaima.msemploye.Mappers.EmprunteurMapper;
import ma.chaima.msemploye.Repos.EmprunteurRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmprunteurServiceImpl implements EmprunteurService {
    private final EmprunteurRepository emprunteurRepository;
    private final EmprunteurMapper emprunteurMapper;

    public EmprunteurServiceImpl(EmprunteurRepository emprunteurRepository, EmprunteurMapper emprunteurMapper) {
        this.emprunteurRepository = emprunteurRepository;
        this.emprunteurMapper = emprunteurMapper;
    }

    @Override
    public EmprunteurResponseDTO createEmprunteur(EmprunteurRequestDTO dto) {
        if (emprunteurRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Un emprunteur avec l'email " + dto.getEmail() + " existe déjà.");
        }

        Emprunteur emprunteur = emprunteurMapper.toEntity(dto);
        emprunteur = emprunteurRepository.save(emprunteur);

        return emprunteurMapper.toResponseDto(emprunteur);
    }

    @Override
    public EmprunteurResponseDTO getEmprunteurById(Long id) {
        Emprunteur emprunteur = emprunteurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Emprunteur non trouvé avec l'ID : " + id));
        return emprunteurMapper.toResponseDto(emprunteur);
    }

    @Override
    public List<EmprunteurResponseDTO> getAllEmprunteurs() {
        return emprunteurRepository.findAll().stream()
                .map(emprunteurMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<EmprunteurResponseDTO> getAllEmprunteursPage(java.awt.print.Pageable pageable) {
        return null;
    }

    @Override
    public void deleteEmprunteur(Long id) {
        if (!emprunteurRepository.existsById(id)) {
            throw new NotFoundException("Impossible de supprimer : Emprunteur non trouvé avec l'ID : " + id);
        }
        // Note : Plus tard, il faudra vérifier auprès du msPret si l'emprunteur a des prêts en cours via FeignClient
        emprunteurRepository.deleteById(id);
    }
}

package ma.chaima.msmateriel.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.chaima.msmateriel.DTOs.MaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielResponseDTO;
import ma.chaima.msmateriel.Entities.Material;
import ma.chaima.msmateriel.Enums.EtatMateriel;
import ma.chaima.msmateriel.Exceptions.BusinessException;
import ma.chaima.msmateriel.Exceptions.DuplicateResourceException;
import ma.chaima.msmateriel.Exceptions.NotFoundException;
import ma.chaima.msmateriel.Mappers.MaterielMapper;
import ma.chaima.msmateriel.Repo.MaterielRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class MaterielServiceImpl implements MaterielService {

    private final MaterielRepository materielRepository;
    private final MaterielMapper materielMapper;

    @Override
    public MaterielResponseDTO createMateriel(MaterielRequestDTO dto) {
        if (materielRepository.existsByNumeroSerie(dto.getNumeroSerie())) {
            throw new DuplicateResourceException("Un matériel avec ce numéro de série existe déjà");
        }

        Material materiel = materielMapper.toEntity(dto);
        if (materiel.getEtatMateriel() == null) {
            materiel.setEtatMateriel(EtatMateriel.DISPONIBLE);
        }

        materiel = materielRepository.save(materiel);

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public MaterielResponseDTO getMaterielById(Long id) {

        Material materiel = materielRepository.findById(id)
                .orElseThrow(() -> {
                    return new NotFoundException("Matériel non trouvé avec l'id: " + id);
                });

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public List<MaterielResponseDTO> getAllMateriels() {

        return materielRepository.findAll()
                .stream()
                .map(materielMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public MaterielResponseDTO updateMateriel(Long id, MaterielRequestDTO dto) {

        Material materiel = materielRepository.findById(id)
                .orElseThrow(() -> {
                    return new NotFoundException("Matériel non trouvé avec l'id: " + id);
                });

        if (!materiel.getNumeroSerie().equals(dto.getNumeroSerie())
                && materielRepository.existsByNumeroSerie(dto.getNumeroSerie())) {
            throw new DuplicateResourceException("Un matériel avec ce numéro de série existe déjà");
        }

        materielMapper.updateEntityFromRequest(dto, materiel);

        materiel = materielRepository.save(materiel);

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public void deleteMateriel(Long id) {

        if (!materielRepository.existsById(id)) {
            throw new NotFoundException("Matériel non trouvé avec l'id: " + id);
        }

        Material materiel = materielRepository.findById(id).orElse(null);
        if (materiel != null && materiel.getEtatMateriel() == EtatMateriel.EMPRUNTE) {
            throw new BusinessException("Impossible de supprimer un matériel qui est actuellement emprunté");
        }

        materielRepository.deleteById(id);
    }

    @Override
    public List<MaterielResponseDTO> getMaterielsByEtat(EtatMateriel etat) {
        return materielRepository.findByEtatMateriel(etat)
                .stream()
                .map(materielMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public MaterielResponseDTO getMaterielByNumeroSerie(String numeroSerie) {

        Material materiel = materielRepository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> {
                    return new NotFoundException("Matériel non trouvé avec le numéro de série: " + numeroSerie);
                });

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public MaterielResponseDTO updateEtatMateriel(Long id, EtatMateriel nouvelEtat) {
        Material materiel = materielRepository.findById(id)
                .orElseThrow(() -> {
                    return new NotFoundException("Matériel non trouvé avec l'id: " + id);
                });

        validateEtatTransition(materiel.getEtatMateriel(), nouvelEtat);

        materiel.setEtatMateriel(nouvelEtat);

        materiel = materielRepository.save(materiel);
        return materielMapper.toResponseDto(materiel);
    }

    private void validateEtatTransition(EtatMateriel ancienEtat, EtatMateriel nouvelEtat) {
        if (ancienEtat == EtatMateriel.EN_PANNE && nouvelEtat == EtatMateriel.EMPRUNTE) {
            throw new BusinessException("Un matériel en panne ne peut pas être emprunté");
        }

        if (ancienEtat == EtatMateriel.EN_MAINTENANCE && nouvelEtat == EtatMateriel.EMPRUNTE) {
            throw new BusinessException("Un matériel en maintenance ne peut pas être emprunté");
        }
    }

    @Override
    public Page<MaterielResponseDTO> getAllMaterielsPage(Pageable pageable) {
        log.debug("Récupération paginée des matériels, page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        return materielRepository.findAll(pageable)
                .map(materielMapper::toResponseDto);
    }
}
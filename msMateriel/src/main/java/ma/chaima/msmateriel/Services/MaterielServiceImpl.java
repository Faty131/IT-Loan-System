package ma.chaima.msmateriel.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.chaima.msmateriel.DTOs.CreateMaterielRequestDTO;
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
    public MaterielResponseDTO createMateriel(CreateMaterielRequestDTO dto) {
        log.info("Création d'un nouveau matériel avec le numéro de série: {}", dto.getNumeroSerie());

        if (materielRepository.existsByNumeroSerie(dto.getNumeroSerie())) {
            log.error("Tentative de création d'un matériel avec un numéro de série existant: {}", dto.getNumeroSerie());
            throw new DuplicateResourceException("Un matériel avec ce numéro de série existe déjà");
        }

        Material materiel = materielMapper.toEntityFromCreateRequest(dto);
        // Assurez-vous que l'état par défaut est défini si null
        if (materiel.getEtatMateriel() == null) {
            materiel.setEtatMateriel(EtatMateriel.DISPONIBLE);
        }

        materiel = materielRepository.save(materiel);
        log.info("Matériel créé avec succès, ID: {}", materiel.getId());

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public MaterielResponseDTO getMaterielById(Long id) {
        log.debug("Récupération du matériel avec ID: {}", id);

        Material materiel = materielRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Matériel non trouvé avec l'ID: {}", id);
                    return new NotFoundException("Matériel non trouvé avec l'id: " + id);
                });

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public List<MaterielResponseDTO> getAllMateriels() {
        log.debug("Récupération de tous les matériels");

        return materielRepository.findAll()
                .stream()
                .map(materielMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public MaterielResponseDTO updateMateriel(Long id, MaterielRequestDTO dto) {
        log.info("Mise à jour du matériel avec ID: {}", id);

        Material materiel = materielRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Matériel non trouvé avec l'ID: {}", id);
                    return new NotFoundException("Matériel non trouvé avec l'id: " + id);
                });

        // Vérifier si le numéro de série a changé et s'il existe déjà
        if (!materiel.getNumeroSerie().equals(dto.getNumeroSerie())
                && materielRepository.existsByNumeroSerie(dto.getNumeroSerie())) {
            log.error("Numéro de série déjà utilisé: {}", dto.getNumeroSerie());
            throw new DuplicateResourceException("Un matériel avec ce numéro de série existe déjà");
        }

        materielMapper.updateEntityFromRequest(dto, materiel);

        materiel = materielRepository.save(materiel);
        log.info("Matériel mis à jour avec succès, ID: {}", materiel.getId());

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public void deleteMateriel(Long id) {
        log.info("Suppression du matériel avec ID: {}", id);

        if (!materielRepository.existsById(id)) {
            log.error("Tentative de suppression d'un matériel inexistant avec l'ID: {}", id);
            throw new NotFoundException("Matériel non trouvé avec l'id: " + id);
        }

        // Vérifier si le matériel est actuellement emprunté
        Material materiel = materielRepository.findById(id).orElse(null);
        if (materiel != null && materiel.getEtatMateriel() == EtatMateriel.EMPRUNTE) {
            log.error("Impossible de supprimer un matériel emprunté, ID: {}", id);
            throw new BusinessException("Impossible de supprimer un matériel qui est actuellement emprunté");
        }

        materielRepository.deleteById(id);
        log.info("Matériel supprimé avec succès, ID: {}", id);
    }

    @Override
    public List<MaterielResponseDTO> getMaterielsByEtat(EtatMateriel etat) {
        log.debug("Récupération des matériels avec état: {}", etat);

        // Utilisation de findByEtat (convention Spring Data) au lieu de getMaterielsByEtat
        return materielRepository.findByEtatMateriel(etat)
                .stream()
                .map(materielMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public MaterielResponseDTO getMaterielByNumeroSerie(String numeroSerie) {
        log.debug("Récupération du matériel avec numéro de série: {}", numeroSerie);

        // Utilisation de findByNumeroSerie (convention Spring Data)
        Material materiel = materielRepository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> {
                    log.error("Matériel non trouvé avec le numéro de série: {}", numeroSerie);
                    return new NotFoundException("Matériel non trouvé avec le numéro de série: " + numeroSerie);
                });

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public MaterielResponseDTO updateEtatMateriel(Long id, EtatMateriel nouvelEtat) {
        log.info("Mise à jour de l'état du matériel ID: {} vers {}", id, nouvelEtat);

        Material materiel = materielRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Matériel non trouvé avec l'ID: {}", id);
                    return new NotFoundException("Matériel non trouvé avec l'id: " + id);
                });

        // Validation des transitions d'état
        validateEtatTransition(materiel.getEtatMateriel(), nouvelEtat);

        materiel.setEtatMateriel(nouvelEtat);

        materiel = materielRepository.save(materiel);
        log.info("État du matériel mis à jour avec succès, ID: {}", materiel.getId());

        return materielMapper.toResponseDto(materiel);
    }

    @Override
    public boolean existsByNumeroSerie(String numeroSerie) {
        return materielRepository.existsByNumeroSerie(numeroSerie);
    }

    @Override
    public boolean isMaterielDisponible(Long id) {
        return materielRepository.findById(id)
                .map(materiel -> materiel.getEtatMateriel() == EtatMateriel.DISPONIBLE)
                .orElse(false);
    }

    // Méthodes privées utilitaires
    private void validateEtatTransition(EtatMateriel ancienEtat, EtatMateriel nouvelEtat) {
        if (ancienEtat == EtatMateriel.EN_PANNE && nouvelEtat == EtatMateriel.EMPRUNTE) {
            log.error("Transition invalide: EN_PANNE -> EMPRUNTE");
            throw new BusinessException("Un matériel en panne ne peut pas être emprunté");
        }

        if (ancienEtat == EtatMateriel.EN_MAINTENANCE && nouvelEtat == EtatMateriel.EMPRUNTE) {
            log.error("Transition invalide: EN_MAINTENANCE -> EMPRUNTE");
            throw new BusinessException("Un matériel en maintenance ne peut pas être emprunté");
        }
    }

    // Méthodes supplémentaires pour la pagination
    @Override
    public Page<MaterielResponseDTO> getAllMaterielsPage(Pageable pageable) {
        log.debug("Récupération paginée des matériels, page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        return materielRepository.findAll(pageable)
                .map(materielMapper::toResponseDto);
    }

    @Override
    public List<MaterielResponseDTO> searchMateriels(String keyword) {
        log.debug("Recherche de matériels avec le mot-clé: {}", keyword);

        String lowerKeyword = keyword.toLowerCase();

        return materielRepository.findAll()
                .stream()
                .filter(materiel ->
                        (materiel.getMarque() != null && materiel.getMarque().toLowerCase().contains(lowerKeyword)) ||
                                (materiel.getModele() != null && materiel.getModele().toLowerCase().contains(lowerKeyword)) ||
                                (materiel.getNumeroSerie() != null && materiel.getNumeroSerie().toLowerCase().contains(lowerKeyword))
                )
                .map(materielMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
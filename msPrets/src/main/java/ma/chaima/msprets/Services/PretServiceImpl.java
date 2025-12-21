package ma.chaima.msprets.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.chaima.msprets.DTOs.PretRequestDTO;
import ma.chaima.msprets.DTOs.PretResponseDTO;
import ma.chaima.msprets.Entities.Pret;
import ma.chaima.msprets.Enums.StatutPret;
import ma.chaima.msprets.Exceptions.NotFoundException;
import ma.chaima.msprets.Mappers.PretMapper;
import ma.chaima.msprets.Repos.PretRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PretServiceImpl implements PretService {

    private final PretRepository pretRepository;
    private final PretMapper pretMapper;

    @Override
    public PretResponseDTO creerPret(PretRequestDTO dto) {
        Pret pret = pretMapper.toEntity(dto);
        pret.setDatePret(LocalDate.now());
        pret.setStatut(StatutPret.EN_COURS);

        pret = pretRepository.save(pret);
        return pretMapper.toResponseDto(pret);
    }

    @Override
    public PretResponseDTO getPretById(Long id) {
        Pret pret = pretRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Prêt introuvable avec l'id: " + id));

        return pretMapper.toResponseDto(pret);
    }

    @Override
    public List<PretResponseDTO> getAllPrets() {
        return pretRepository.findAll()
                .stream()
                .map(pretMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PretResponseDTO> getPretsByEmprunteur(Long emprunteurId) {
        return pretRepository.findByEmprunteurId(emprunteurId)
                .stream()
                .map(pretMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
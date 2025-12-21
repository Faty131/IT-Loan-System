package ma.chaima.msemploye.Mappers;

import ma.chaima.msemploye.DTOs.EmprunteurRequestDTO;
import ma.chaima.msemploye.DTOs.EmprunteurResponseDTO;
import ma.chaima.msemploye.Entities.Emprunteur;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmprunteurMapper {
    EmprunteurResponseDTO toResponseDto(Emprunteur emprunteur);
    Emprunteur toEntity(EmprunteurRequestDTO dto);
}

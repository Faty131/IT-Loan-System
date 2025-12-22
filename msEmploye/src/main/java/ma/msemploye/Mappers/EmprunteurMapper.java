package ma.msemploye.Mappers;

import ma.msemploye.DTOs.EmprunteurRequestDTO;
import ma.msemploye.DTOs.EmprunteurResponseDTO;
import ma.msemploye.Entities.Emprunteur;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmprunteurMapper {
    EmprunteurResponseDTO toResponseDto(Emprunteur emprunteur);
    Emprunteur toEntity(EmprunteurRequestDTO dto);
}

package ma.msmateriel.Mappers;

import ma.msmateriel.DTOs.MaterielRequestDTO;
import ma.msmateriel.DTOs.MaterielResponseDTO;
import ma.msmateriel.Entities.Material;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MaterielMapper {
    Material toEntity(MaterielRequestDTO dto);
    MaterielResponseDTO toResponseDto(Material materiel);
    void updateEntityFromRequest(MaterielRequestDTO dto, @MappingTarget Material materiel);
}
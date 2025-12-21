package ma.chaima.msmateriel.Mappers;

import ma.chaima.msmateriel.DTOs.MaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielResponseDTO;
import ma.chaima.msmateriel.Entities.Material;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MaterielMapper {
    Material toEntity(MaterielRequestDTO dto);
    MaterielResponseDTO toResponseDto(Material materiel);
    void updateEntityFromRequest(MaterielRequestDTO dto, @MappingTarget Material materiel);
}
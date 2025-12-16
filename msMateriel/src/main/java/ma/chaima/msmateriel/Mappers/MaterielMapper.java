package ma.chaima.msmateriel.Mappers;

import ma.chaima.msmateriel.DTOs.CreateMaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielResponseDTO;
import ma.chaima.msmateriel.Entities.Material;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface MaterielMapper {
    MaterielMapper INSTANCE = Mappers.getMapper(MaterielMapper.class);

    MaterielResponseDTO toResponseDto(Material materiel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "etat", expression = "java(com.itloan.materiel.enums.EtatMateriel.DISPONIBLE)")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "dateAcquisition", expression = "java(java.time.LocalDateTime.now())")
    Material toEntityFromCreateRequest(CreateMaterielRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "dateAcquisition", ignore = true)
    Material toEntityFromRequest(MaterielRequestDTO dto);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "dateAcquisition", ignore = true)
    void updateEntityFromRequest(MaterielRequestDTO dto, @org.mapstruct.MappingTarget Material materiel);
}

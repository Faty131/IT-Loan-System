package ma.chaima.msmateriel.Mappers;

import ma.chaima.msmateriel.DTOs.CreateMaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielRequestDTO;
import ma.chaima.msmateriel.DTOs.MaterielResponseDTO;
import ma.chaima.msmateriel.Entities.Material;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class MaterielMapper {

    // Convertit l'entité Material en DTO de réponse
    public MaterielResponseDTO toResponseDto(Material material) {
        if (material == null) {
            return null;
        }
        MaterielResponseDTO dto = new MaterielResponseDTO();
        BeanUtils.copyProperties(material, dto);
        return dto;
    }

    // Convertit le DTO de création en nouvelle entité Material
    public Material toEntityFromCreateRequest(CreateMaterielRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Material material = new Material();
        BeanUtils.copyProperties(dto, material);
        // L'état par défaut (ex: DISPONIBLE) est souvent géré ici ou dans le service
        return material;
    }

    // Met à jour une entité existante avec les données du DTO de modification
    public void updateEntityFromRequest(MaterielRequestDTO dto, Material material) {
        if (dto == null || material == null) {
            return;
        }
        // On copie les propriétés. On ignore "id" pour ne pas écraser l'ID de l'entité avec null ou une mauvaise valeur
        BeanUtils.copyProperties(dto, material, "id");
    }
}
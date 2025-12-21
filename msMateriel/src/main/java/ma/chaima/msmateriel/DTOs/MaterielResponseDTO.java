package ma.chaima.msmateriel.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.chaima.msmateriel.Entities.Material;
import ma.chaima.msmateriel.Enums.EtatMateriel;
import ma.chaima.msmateriel.Enums.TypeMateriel;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterielResponseDTO {
    private Long id;
    private TypeMateriel typeMateriel;
    private String marque;
    private String modele;
    private String numeroSerie;
    private EtatMateriel etatMateriel;
    private String localisation;
}

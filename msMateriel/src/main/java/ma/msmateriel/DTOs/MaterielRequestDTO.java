package ma.msmateriel.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.msmateriel.Enums.EtatMateriel;
import ma.msmateriel.Enums.TypeMateriel;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterielRequestDTO {

    private TypeMateriel typeMateriel;
    private String marque;
    private String modele;
    private String numeroSerie;
    private EtatMateriel etatMateriel;
    private String localisation;

}

package ma.chaima.msmateriel.DTOs;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.chaima.msmateriel.Enums.TypeMateriel;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateMaterielRequestDTO {

    private TypeMateriel type;

    private String marque;

    private String modele;

    private String numeroSerie;

    private String localisation;
    private String description;
}

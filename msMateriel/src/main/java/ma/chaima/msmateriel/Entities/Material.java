package ma.chaima.msmateriel.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.chaima.msmateriel.Enums.EtatMateriel;
import ma.chaima.msmateriel.Enums.TypeMateriel;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String type;
    private String marque;
    private String modele;
    private String numeroSerie;
    private String localisation;

    private TypeMateriel typeMateriel;
    private EtatMateriel etatMateriel;
}

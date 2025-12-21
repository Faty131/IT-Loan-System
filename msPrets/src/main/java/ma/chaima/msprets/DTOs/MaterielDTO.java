package ma.chaima.msprets.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterielDTO {
    private Long id;
    private String type;
    private String marque;
    private String numeroSerie;
    private String etatMateriel;
}

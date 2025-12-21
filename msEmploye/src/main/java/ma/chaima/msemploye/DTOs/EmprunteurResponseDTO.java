package ma.chaima.msemploye.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.chaima.msemploye.Enums.TypeEmprunteur;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmprunteurResponseDTO {
    private Long id;
    private String nom;
    private String email;
    private String departement;
    private String telephone;
    private TypeEmprunteur type;
}

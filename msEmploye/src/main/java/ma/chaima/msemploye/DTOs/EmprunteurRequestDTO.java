package ma.chaima.msemploye.DTOs;

import lombok.Data;
import ma.chaima.msemploye.Enums.TypeEmprunteur;

@Data
public class EmprunteurRequestDTO {
    private String nom;
    private String email;
    private String departement;
    private String telephone;
    private TypeEmprunteur type;
}

package ma.chaima.msprets.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.chaima.msprets.Enums.StatutPret;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PretResponseDTO {
    private Long id;
    private LocalDate datePret;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetour;
    private StatutPret statut;

    private MaterielDTO materiel;
    private EmprunteurDTO emprunteur;
}

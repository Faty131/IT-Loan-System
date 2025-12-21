package ma.chaima.msprets.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PretRequestDTO {
    private Long emprunteurId;
    private Long materielId;
    private LocalDate dateRetourPrevue;
}

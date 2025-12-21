package ma.chaima.msprets.Mappers;

import ma.chaima.msprets.DTOs.PretRequestDTO;
import ma.chaima.msprets.DTOs.PretResponseDTO;
import ma.chaima.msprets.Entities.Pret;
import org.springframework.stereotype.Component;

@Component
public class PretMapper {

    public Pret toEntity(PretRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Pret.builder()
                .emprunteurId(dto.getEmprunteurId())
                .materielId(dto.getMaterielId())
                .dateRetourPrevue(dto.getDateRetourPrevue())
                .build();
    }

    public PretResponseDTO toResponseDto(Pret pret) {
        if (pret == null) {
            return null;
        }

        PretResponseDTO dto = new PretResponseDTO();
        dto.setId(pret.getId());
        dto.setDatePret(pret.getDatePret());
        dto.setDateRetourPrevue(pret.getDateRetourPrevue());
        dto.setDateRetour(pret.getDateRetour());
        dto.setStatut(pret.getStatut());

        // Les DTOs emprunteur et materiel seront remplis par le service
        // via des appels aux autres microservices

        return dto;
    }
}

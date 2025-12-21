package ma.chaima.msemploye.Repos;

import ma.chaima.msemploye.Entities.Emprunteur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmprunteurRepository extends JpaRepository<Emprunteur, Long> {
    boolean existsByEmail(String email);

    Optional<Emprunteur> findByEmail(String email);
}

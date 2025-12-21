package ma.chaima.msprets.Repos;

import ma.chaima.msprets.Entities.Pret;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PretRepository extends JpaRepository<Pret, Long> {
    List<Pret> findByEmprunteurId(Long emprunteurId);
}

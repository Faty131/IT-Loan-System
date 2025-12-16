package ma.chaima.msmateriel.Repo;

import ma.chaima.msmateriel.Entities.Material;
import ma.chaima.msmateriel.Enums.EtatMateriel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaterielRepository extends JpaRepository<Material, Long> {

    // Vérifie si un matériel existe par son numéro de série (retourne un booléen)
    boolean existsByNumeroSerie(String numeroSerie);

    // Trouve un matériel par son numéro de série (retourne un Optional pour gérer l'absence)
    Optional<Material> findByNumeroSerie(String numeroSerie);

    // Trouve la liste des matériels selon leur état (ex: DISPONIBLE, EN_PANNE...)
    // Attention: Le nom de la méthode doit correspondre exactement au champ 'etatMateriel' dans l'entité Material
    List<Material> findByEtatMateriel(EtatMateriel etatMateriel);
}
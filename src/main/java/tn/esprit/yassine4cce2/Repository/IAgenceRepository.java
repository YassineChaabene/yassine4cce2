package tn.esprit.yassine4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.yassine4cce2.Domain.Agence;
import tn.esprit.yassine4cce2.Domain.Vehicule;

public interface IAgenceRepository extends JpaRepository<Agence,Long > {
}

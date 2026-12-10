package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
public interface IContratRepository extends JpaRepository<Contrat, Long> {
}
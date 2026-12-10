package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
public interface IPaiementRepository extends JpaRepository<Paiement, Long> {
}
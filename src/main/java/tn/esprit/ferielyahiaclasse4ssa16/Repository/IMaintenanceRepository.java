package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Maintenance;
public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {

}
package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Employe;
public interface IEmployeRepository extends JpaRepository<Employe, Long> {

}
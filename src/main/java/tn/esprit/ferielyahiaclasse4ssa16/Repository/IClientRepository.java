package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Client;
public interface IClientRepository extends JpaRepository<Client, Long> {

}
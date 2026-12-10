package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Employe;
import java.util.List;
public interface IEmployeService {
    Employe addEmploye(Employe employe);
    Employe updateEmploye(Employe employe);
    void deleteEmploye(Long id);
    Employe getEmployeById(Long id);
    List<Employe> getAllEmployes();
    Employe assignToAgence(Long id, Long agenceId);
    Employe unassignFromAgence(Long idEmploye);
}

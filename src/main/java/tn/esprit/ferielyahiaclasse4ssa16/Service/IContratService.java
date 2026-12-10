package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Contrat;
import java.util.List;
public interface IContratService {
    Contrat getContratById(Long id);
    Contrat addContrat(Contrat contrat);
    Contrat updateContrat(Contrat contrat);
    void deleteContrat(Long id);
    List<Contrat> getAllContrats();
    Contrat assignToReservation(Long idContrat, Long idReservation);
    Contrat unassignFromReservation(Long idContrat);
}
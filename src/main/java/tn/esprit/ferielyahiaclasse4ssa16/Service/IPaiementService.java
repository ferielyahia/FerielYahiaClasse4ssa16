package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Paiement;
import java.util.List;
public interface IPaiementService {
    Paiement getPaiementById(Long id);
    Paiement addPaiement(Paiement paiement);
    Paiement updatePaiement(Paiement paiement);
    void deletePaiement(Long id);
    List<Paiement> getAllPaiements();
    Paiement assignToContrat(Long idPaiement, Long idContrat);
    Paiement unassignFromContrat(Long idPaiement);
}
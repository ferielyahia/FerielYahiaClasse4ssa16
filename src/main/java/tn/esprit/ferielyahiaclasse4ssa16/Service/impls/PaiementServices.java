package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Paiement;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Contrat;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IPaiementRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IContratRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IPaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class PaiementServices implements IPaiementService {
    private final IPaiementRepository ipaiementRepository;
    private final IContratRepository icontratRepository;
    @Override
    public Paiement getPaiementById(Long id) {return ipaiementRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Paiement not found"));}
    @Override
    public Paiement addPaiement(Paiement paiement) {return ipaiementRepository.save(paiement);}
    @Override
    public Paiement updatePaiement(Paiement paiement) {return ipaiementRepository.save(paiement);}
    @Override
    public void deletePaiement(Long id) {ipaiementRepository.deleteById(id);}
    @Override
    public List<Paiement> getAllPaiements() {return ipaiementRepository.findAll();}
    @Override
    public Paiement assignToContrat(Long idPaiement, Long idContrat) {
        Paiement paiement = ipaiementRepository.findById(idPaiement).orElseThrow(() -> new EntityNotFoundException("Paiement not found"));
        Contrat contrat = icontratRepository.findById(idContrat).orElseThrow(() -> new EntityNotFoundException("Contrat not found"));
        paiement.setContrat(contrat);
        return ipaiementRepository.save(paiement);}
    @Override
    public Paiement unassignFromContrat(Long idPaiement) {
        Paiement paiement = ipaiementRepository.findById(idPaiement).orElseThrow(() -> new EntityNotFoundException("Paiement not found"));
        paiement.setContrat(null);
        return ipaiementRepository.save(paiement);}
}
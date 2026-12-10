package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Contrat;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Reservation;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IContratRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IReservationRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IContratService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ContratServices implements IContratService {
    private final IContratRepository icontratRepository;
    private final IReservationRepository ireservationRepository;
    @Override
    public Contrat getContratById(Long id) {return icontratRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Contrat not found"));}
    @Override
    public Contrat addContrat(Contrat contrat) {return icontratRepository.save(contrat);}
    @Override
    public Contrat updateContrat(Contrat contrat) {return icontratRepository.save(contrat);}
    @Override
    public void deleteContrat(Long id) {icontratRepository.deleteById(id);}
    @Override
    public List<Contrat> getAllContrats() {return icontratRepository.findAll();}
    @Override
    public Contrat assignToReservation(Long idContrat, Long idReservation) {
        Contrat contrat = icontratRepository.findById(idContrat).orElseThrow(() -> new EntityNotFoundException("Contrat not found"));
        Reservation reservation = ireservationRepository.findById(idReservation).orElseThrow(() -> new EntityNotFoundException("Reservation not found"));
        reservation.setContrat(contrat);
        contrat.setReservation(reservation);
        ireservationRepository.save(reservation);
        return icontratRepository.save(contrat);}
    @Override
    public Contrat unassignFromReservation(Long idContrat) {
        Contrat contrat = icontratRepository.findById(idContrat).orElseThrow(() -> new EntityNotFoundException("Contrat not found"));
        Reservation reservation = contrat.getReservation();
        if (reservation != null) {reservation.setContrat(null);
            contrat.setReservation(null);
            ireservationRepository.save(reservation);}
        return icontratRepository.save(contrat);
    }
}
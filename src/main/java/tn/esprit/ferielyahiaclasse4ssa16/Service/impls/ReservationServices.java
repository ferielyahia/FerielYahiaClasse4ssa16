package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Client;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Reservation;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IClientRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IReservationRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IVehiculeRapository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IReservationService;

import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationService {
    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRapository vehiculeRapository;
    @Override
    public Reservation addReservation(Reservation reservation) {return reservationRepository.save(reservation);}
    @Override
    public Reservation updateReservation(Reservation reservation) {return reservationRepository.save(reservation);}
    @Override
    public void deleteReservation(Long id) {reservationRepository.deleteById(id);}
    @Override
    public Reservation getReservationById(Long id) {return reservationRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Reservation not found"));}
    @Override
    public List<Reservation> getAllReservations() {return reservationRepository.findAll();}
    @Override
    public Reservation assignToClient(Long id, Long idClient) {
        Reservation reservation = getReservationById(id);
        Client client = clientRepository.findById(idClient).orElseThrow(() -> new EntityNotFoundException("Client not found"));
        reservation.setClient(client);
        return reservationRepository.save(reservation);}
    @Override
    public Reservation assignToVehicule(Long id, Long idVehicule) {
        Reservation reservation = getReservationById(id);
        Vehicule vehicule = vehiculeRapository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("Vehicule not found"));
        reservation.setVehicule(vehicule);
        return reservationRepository.save(reservation);}
    @Override
    public Reservation unassignFromClient(Long idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(() -> new EntityNotFoundException("Reservation not found"));
        reservation.setClient(null);
        return reservationRepository.save(reservation);}
    @Override
    public Reservation unassignFromVehicule(Long idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(() -> new EntityNotFoundException("Reservation not found"));
        reservation.setVehicule(null);
        return reservationRepository.save(reservation);}

    @Override
    public List<Reservation> getResParDate(LocalDate date) {
        return reservationRepository.afficherLesReservationsParDate(date);
    }
}
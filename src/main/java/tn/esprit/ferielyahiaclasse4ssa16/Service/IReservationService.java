package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;
public interface IReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Long id);
    Reservation getReservationById(Long id);
    List<Reservation> getAllReservations();
    Reservation assignToClient(Long id, Long idClient);
    Reservation assignToVehicule(Long id, Long idVehicule);
    Reservation unassignFromClient(Long idReservation);
    Reservation unassignFromVehicule(Long idReservation);
    List<Reservation> getResParDate(LocalDate date);
}
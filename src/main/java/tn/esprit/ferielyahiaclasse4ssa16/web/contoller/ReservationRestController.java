package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Reservation;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IReservationService;

import java.time.LocalDate;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Reservation Feriel", description = "gestion: reservations")
@RequestMapping("reservation")
public class ReservationRestController {
    private final IReservationService reservationService;
    private final IReservationService iReservationService;

    @PostMapping("add")
    Reservation addReservation(@RequestBody Reservation reservation) {return reservationService.addReservation(reservation);}
    @GetMapping("get/{id}")
    Reservation getReservation(@PathVariable Long id) {return reservationService.getReservationById(id);}
    @PutMapping("{id}")
    Reservation updateReservation(@RequestBody Reservation reservation, @PathVariable Long id) {return reservationService.updateReservation(reservation);}
    @DeleteMapping("{id}")
    void deleteReservation(@PathVariable Long id) {reservationService.deleteReservation(id);}
    @GetMapping("getAll")
    List<Reservation> getAllReservations() {return reservationService.getAllReservations();}
    @PutMapping("{idReservation}/client/{idClient}")
    Reservation assignToClient(@PathVariable Long idReservation, @PathVariable Long idClient) {return reservationService.assignToClient(idReservation, idClient);}
    @PutMapping("{idReservation}/vehicule/{idVehicule}")
    Reservation assignToVehicule(@PathVariable Long idReservation, @PathVariable Long idVehicule) {return reservationService.assignToVehicule(idReservation, idVehicule);}
    @DeleteMapping("{idReservation}/client")
    public Reservation unassignFromClient(@PathVariable Long idReservation) {return reservationService.unassignFromClient(idReservation);}
    @DeleteMapping("{idReservation}/vehicule")
    public Reservation unassignFromVehicule(@PathVariable Long idReservation) {return reservationService.unassignFromVehicule(idReservation);}
    @GetMapping("/getParDate/{date}")
    List<Reservation> afficherParDate(@PathVariable LocalDate date) {
        return iReservationService.getResParDate(date);
    }
}
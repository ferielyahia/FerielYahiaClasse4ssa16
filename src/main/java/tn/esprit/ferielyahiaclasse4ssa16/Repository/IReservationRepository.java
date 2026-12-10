package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :d ")
    List<Reservation> afficherLesReservationsParDate(@Param("d")LocalDate date);


}
package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRapository extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    @Query("SELECT v from Vehicule v JOIN v.reservations res JOIN res.client c where c.email= :Email")
    List<Vehicule> afficherVehiculeReserves(String Email);
    //select v from vehicule v join v.reservations res where res.client.email=: Email <=version optimisée
}

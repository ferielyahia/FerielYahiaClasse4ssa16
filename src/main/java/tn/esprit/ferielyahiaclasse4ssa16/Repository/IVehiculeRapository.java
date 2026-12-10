package tn.esprit.ferielyahiaclasse4ssa16.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.StatutVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.NbVehiculesAgenceDTO;
import java.time.LocalDate;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRapository extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    @Query("SELECT v from Vehicule v JOIN v.reservations res JOIN res.client c where c.email= :Email")
    List<Vehicule> afficherVehiculeReserves(String Email);
    //select v from vehicule v join v.reservations res where res.client.email=: Email <=version optimisée
    // K1 — Véhicules d'une marque
    List<Vehicule> findByMarque(String marque);

    // K2 — Véhicules d'une catégorie et d'un statut
    List<Vehicule> findByCategorieAndStatut(
            CategorieVehicule categorie, StatutVehicule statut);

    // K3 — Tarif entre min et max, trié par tarif croissant
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(
            BigDecimal min, BigDecimal max);

    // K4 — Modèle contenant un mot-clé, sans tenir compte de la casse
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);

    // K5 — Véhicules appartenant à une liste de catégories
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    // K6 — Vérifier si une immatriculation existe déjà
    boolean existsByImmatriculation(String immatriculation);

    // K7 — Nombre de véhicules dans un statut
    long countByStatut(StatutVehicule statut);

    // K8 — Les 3 véhicules les moins chers
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();

    // K9 — Véhicules d'une agence par son identifiant
    List<Vehicule> findByAgence_IdAgence(Long agenceId);

    // K10 — Véhicules sans agence
    List<Vehicule> findByAgenceIsNull();
    // J1 — Véhicules des agences d'une ville
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);
    // J2 — Véhicules possédant un équipement donné
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);
    // J3 — Véhicules possédant au moins N équipements
    @Query(" SELECT v FROM Vehicule v JOIN v.equipements e GROUP BY v  HAVING COUNT(e) >= :n ")
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);
    // J4 — Véhicules déjà réservés par un client
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r JOIN r.client c WHERE c.idClient = :clientId")
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);
    // J5 — Véhicules jamais réservés
    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findJamaisReserves();
    // J6 — Véhicules en maintenance à une date
    @Query("""
    SELECT DISTINCT v
    FROM Maintenance m
    JOIN m.vehicule v
    WHERE m.dateDebut <= :date
    AND m.dateFin >= :date
    """)
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);
    // J7 — Véhicule avec son agence et ses équipements en une seule requête
    @Query("SELECT DISTINCT v FROM Vehicule v LEFT JOIN FETCH v.agence LEFT JOIN FETCH v.equipements WHERE v.idVehicule = :id")
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);
    // J8 — Nombre de véhicules par agence
    @Query(" SELECT new tn.esprit.ferielyahiaclasse4ssa16.web.dto.NbVehiculesAgenceDTO( a.nom, COUNT(v))FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<NbVehiculesAgenceDTO> compterParAgence();
}

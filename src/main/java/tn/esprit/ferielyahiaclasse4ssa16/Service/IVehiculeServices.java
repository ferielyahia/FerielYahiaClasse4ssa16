package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeServices {
    VehiculeResponseDTO addVehicule(VehiculeRequestDTO dto);    Vehicule updateVehicule(Long id, Vehicule vehicule);
    void deleteVehicule(Long id );
    VehiculeResponseDTO getVehiculeById(Long id);
    List<Vehicule> findAll();
    Vehicule assignToAgence(Long id, Long agenceId);
    Vehicule assignToEquipement(Long id, Long idEquipement);
    Vehicule unassignFromAgence(Long idVehicule);
    Vehicule unassignFromEquipement(Long idVehicule, Long idEquipement);
    Vehicule addVehiculeAndAssigneToAgence(Vehicule vehicule , Long idAgence);
    List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculeParCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> afficherVehiculeReserves(String Email);
//    VehiculeDTO toDTO(Vehicule vehicule);
// K1 — Recherche par marque
    List<VehiculeResumeDTO> findByMarque(String marque);
    // K2 — Recherche par catégorie et statut
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    // K3 — Recherche par intervalle de tarif
    List<VehiculeResumeDTO> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);
    // K4 — Recherche par mot-clé dans le modèle
    List<VehiculeResumeDTO> findByModeleContainingIgnoreCase(String motCle);
    // K5 — Recherche par liste de catégories
    List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories);
    // K6 — Vérifier l'existence d'une immatriculation
    boolean existsByImmatriculation(String immatriculation);
    // K7 — Compter les véhicules par statut
    long countByStatut(StatutVehicule statut);
    // K8 — Les trois véhicules les moins chers
    List<VehiculeResumeDTO> findTop3ByOrderByTarifJournalierAsc();
    // K9 — Véhicules d'une agence
    List<VehiculeResumeDTO> findByAgence_IdAgence(Long agenceId);
    // K10 — Véhicules sans agence
    List<VehiculeResumeDTO> findByAgenceIsNull();

    // J1 à J8
    List<Vehicule> findByVilleAgence(String ville);
    List<Vehicule> findByEquipement(String libelle);
    List<Vehicule> findAvecAuMoinsNEquipements(long n);
    List<Vehicule> findReservesParClient(Long clientId);
    List<Vehicule> findJamaisReserves();
    List<Vehicule> findEnMaintenanceLe(LocalDate date);
    Optional<Vehicule> findByIdAvecEquipements(Long id);
    List<NbVehiculesAgenceDTO> compterParAgence();



    void Alert();
    //methode planifiée

}

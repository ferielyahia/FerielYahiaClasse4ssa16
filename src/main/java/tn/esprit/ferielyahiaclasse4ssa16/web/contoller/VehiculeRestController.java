package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IEquipementService;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IVehiculeServices;
import tn.esprit.ferielyahiaclasse4ssa16.Service.impls.VehiculeServices;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeRequestDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeResponseDTO;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.StatutVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.NbVehiculesAgenceDTO;
@RestController
@RequiredArgsConstructor
@Tag(name="Vehicule Feriel",description ="gestion: vehicules")
@RequestMapping("vehicules")
public class VehiculeRestController {
    private final IVehiculeServices ivehiculeServices;
    private final IEquipementService iequipementService;

    @PostMapping("add")
    public VehiculeResponseDTO addVehicule(
            @Valid @RequestBody VehiculeRequestDTO dto) {

        return ivehiculeServices.addVehicule(dto);
    }

    @GetMapping("get/{id}")
    VehiculeResponseDTO getVehicule(@PathVariable Long id) {
        return ivehiculeServices.getVehiculeById(id);
    }

    @PutMapping("{id}")
    Vehicule updateVehicule(@RequestBody Vehicule vehicule, @PathVariable Long id) {return ivehiculeServices.updateVehicule(id,vehicule);}

    @DeleteMapping("{id}")
    void deleteVehicule(@PathVariable Long id) {
        ivehiculeServices.deleteVehicule(id);
    }

    @GetMapping("getAll")
    List<Vehicule> getAllVehicules() {
        return ivehiculeServices.findAll();
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {return ivehiculeServices.assignToAgence(idVehicule, idAgence);}

    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    Vehicule assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {return ivehiculeServices.assignToEquipement(idVehicule, idEquipement);}

    @DeleteMapping("{idVehicule}/agence")
    public Vehicule unassignFromAgence(@PathVariable Long idVehicule) {return ivehiculeServices.unassignFromAgence(idVehicule);}

    @DeleteMapping("{idVehicule}/equipement/{idEquipement}")
    public Vehicule unassignFromEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {return ivehiculeServices.unassignFromEquipement(idVehicule, idEquipement);}

    @PostMapping("/addVehiculeAndEquipments/{idAgence}")
    Vehicule addVehiculeAndEquipments(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return ivehiculeServices.addVehiculeAndAssigneToAgence(vehicule, idAgence);
    }

    @GetMapping("ListeDeVehiculesParCategorie/{categorie}")
    List<Vehicule> afficherVehicules(@PathVariable CategorieVehicule categorie) {return ivehiculeServices.getVehiculeParCategorie(categorie);}

    @GetMapping("listebyCategAndTarif/{categorie}/{min}/{max}")
    List<Vehicule> afficherVehiculesCatTarif(@PathVariable CategorieVehicule categorie, @PathVariable BigDecimal min,BigDecimal max){
        return ivehiculeServices.getVehiculeParCategorieAndTarifJournalier(categorie,min,max);
    }
    @GetMapping("ListeDeVehiculeReserves/{Email}")
    List<Vehicule> afficherVehiculeReserves(@PathVariable String Email) {
        return ivehiculeServices.afficherVehiculeReserves(Email);
    }
    // K1 — Véhicules par marque
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return ivehiculeServices.findByMarque(marque);
    }
    // K2 — Véhicules par catégorie et statut
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return ivehiculeServices.findByCategorieAndStatut(categorie, statut);
    }
    // K3 — Véhicules par intervalle de tarif
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return ivehiculeServices.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max);
    }
    // K4 — Modèle contenant un mot-clé
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return ivehiculeServices.findByModeleContainingIgnoreCase(motCle);
    }
    // K5 — Véhicules par liste de catégories
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(
            @PathVariable List<CategorieVehicule> categories) {
        return ivehiculeServices.findByCategorieIn(categories);
    }
    // K6 — Vérifier une immatriculation
    @GetMapping("/recherche/immatriculation/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return ivehiculeServices.existsByImmatriculation(immatriculation);
    }
    // K7 — Compter les véhicules par statut
    @GetMapping("/recherche/count/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return ivehiculeServices.countByStatut(statut);
    }
    // K8 — Les 3 véhicules les moins chers
    @GetMapping("/recherche/top3")
    public List<VehiculeResumeDTO> findTop3() {
        return ivehiculeServices.findTop3ByOrderByTarifJournalierAsc();
    }
    // K9 — Véhicules d'une agence
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return ivehiculeServices.findByAgence_IdAgence(agenceId);
    }
    // K10 — Véhicules sans agence
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return ivehiculeServices.findByAgenceIsNull();
    }

    // J1 — Véhicules par ville de l'agence
    @GetMapping("/jpql/ville-agence/{ville}")
    public List<Vehicule> findByVilleAgence(@PathVariable String ville) {
        return ivehiculeServices.findByVilleAgence(ville);
    }

    // J2 — Véhicules possédant un équipement
    @GetMapping("/jpql/equipement/{libelle}")
    public List<Vehicule> findByEquipement(@PathVariable String libelle) {
        return ivehiculeServices.findByEquipement(libelle);
    }

    // J3 — Véhicules ayant au moins N équipements
    @GetMapping("/jpql/au-moins/{n}-equipements")
    public List<Vehicule> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return ivehiculeServices.findAvecAuMoinsNEquipements(n);
    }

    // J4 — Véhicules réservés par un client
    @GetMapping("/jpql/reserves-client/{clientId}")
    public List<Vehicule> findReservesParClient(@PathVariable Long clientId) {
        return ivehiculeServices.findReservesParClient(clientId);
    }

    // J5 — Véhicules jamais réservés
    @GetMapping("/jpql/jamais-reserves")
    public List<Vehicule> findJamaisReserves() {
        return ivehiculeServices.findJamaisReserves();
    }

    // J6 — Véhicules en maintenance à une date
    @GetMapping("/jpql/maintenance/{date}")
    public List<Vehicule> findEnMaintenanceLe(@PathVariable LocalDate date) {
        return ivehiculeServices.findEnMaintenanceLe(date);
    }

    // J7 — Véhicule par ID avec agence et équipements
    @GetMapping("/jpql/{id}/avec-equipements")
    public Optional<Vehicule> findByIdAvecEquipements(@PathVariable Long id) {
        return ivehiculeServices.findByIdAvecEquipements(id);
    }

    // J8 — Nombre de véhicules par agence
    @GetMapping("/jpql/count-par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return ivehiculeServices.compterParAgence();
    }

}


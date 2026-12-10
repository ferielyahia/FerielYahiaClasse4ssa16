package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IEquipementService;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IVehiculeServices;
import tn.esprit.ferielyahiaclasse4ssa16.Service.impls.VehiculeServices;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name="Vehicule Feriel",description ="gestion: vehicules")
@RequestMapping("vehicules")
public class VehiculeRestController {
    private final IVehiculeServices ivehiculeServices;
    private final IEquipementService iequipementService;

    @PostMapping("add")
    Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return ivehiculeServices.addVehicule(vehicule);
    }

    @GetMapping("get/{id}")
    VehiculeDTO getVehicule(@PathVariable Long id) {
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
}


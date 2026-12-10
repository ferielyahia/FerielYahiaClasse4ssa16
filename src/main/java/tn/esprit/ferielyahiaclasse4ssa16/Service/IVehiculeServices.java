package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Long id, Vehicule vehicule);
    void deleteVehicule(Long id );
    VehiculeDTO getVehiculeById(Long id);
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
    void Alert();
    //methode planifiée

}

package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Equipement;
import java.util.List;
public interface IEquipementService {
    Equipement getEquipementById(Long id);
    Equipement addEquipement(Equipement equipement);
    Equipement updateEquipement(Equipement equipement);
    void deleteEquipement(Long id);
    List<Equipement> getAllEquipements();

    Equipement assigneToEquipement(Equipement equipement);
}

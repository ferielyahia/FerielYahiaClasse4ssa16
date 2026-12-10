package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Agence;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Equipement;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IAgencRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IEquipementRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IVehiculeRapository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IVehiculeServices;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {
    private final IVehiculeRapository ivehiculeRapository;
    private final IAgencRepository iagencRepository;
    private final IEquipementRepository iequipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return ivehiculeRapository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Long id ,Vehicule vehicule) {
        return ivehiculeRapository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        ivehiculeRapository.deleteById(id);
    }

    @Override
    public VehiculeDTO getVehiculeById(Long id) {Vehicule vehicule= ivehiculeRapository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
    return  vehiculeMapper.toDto(vehicule);}

    @Override
    public List<Vehicule> findAll() {
        return ivehiculeRapository.findAll();
    }

    @Override
    public Vehicule assignToAgence(Long id, Long agenceId) {
        Vehicule vehicule = ivehiculeRapository.findById(id).orElseThrow(()-> new EntityNotFoundException("not found"));
        Agence agence = iagencRepository.findById(agenceId).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule assignToEquipement(Long id, Long idEquipement) {
        Vehicule vehicule = ivehiculeRapository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        Equipement equipement= iequipementRepository.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().add(equipement);return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule unassignFromAgence(Long idVehicule) {
        Vehicule vehicule = ivehiculeRapository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("Vehicule not found"));
        vehicule.setAgence(null);
        return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule unassignFromEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = ivehiculeRapository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("Vehicule not found"));
        Equipement equipement = iequipementRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("Equipement not found"));
        vehicule.getEquipements().remove(equipement);
        return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule addVehiculeAndAssigneToAgence(Vehicule vehicule , Long idAgence){
        Agence agence = iagencRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("Not found"));
        vehicule.setAgence(agence);
        return ivehiculeRapository.save(vehicule);}

    @Override
    public List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie) {
        return ivehiculeRapository.findByCategorie(categorie);
    }


    @Override
    public List<Vehicule> getVehiculeParCategorieAndTarifJournalier(CategorieVehicule categorie,BigDecimal min,BigDecimal max) {
        return ivehiculeRapository.findByCategorieAndTarifJournalierBetween(categorie,min,max);
    }

    @Override
    public List<Vehicule> afficherVehiculeReserves(String Email) {
        return ivehiculeRapository.afficherVehiculeReserves(Email);
    }
    @Scheduled(cron ="0 30 8 * * 1")
    @Override
    public void Alert() {
        log.info("Alert Planifie");
    }

}

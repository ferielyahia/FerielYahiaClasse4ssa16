package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Maintenance;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IMaintenanceRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IVehiculeRapository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IMaintenanceService;
import java.util.List;
@Service
@RequiredArgsConstructor
public class MaintenanceServices implements IMaintenanceService {
    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRapository vehiculeRapository;
    @Override
    public Maintenance addMaintenance(Maintenance maintenance) {return maintenanceRepository.save(maintenance);}
    @Override
    public Maintenance updateMaintenance(Maintenance maintenance) {return maintenanceRepository.save(maintenance);}
    @Override
    public void deleteMaintenance(Long id) {maintenanceRepository.deleteById(id);}
    @Override
    public Maintenance getMaintenanceById(Long id) {return maintenanceRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Maintenance not found"));}
    @Override
    public List<Maintenance> getAllMaintenances() {return maintenanceRepository.findAll();}
    @Override
    public Maintenance assignToVehicule(Long id, Long idVehicule) {
        Maintenance maintenance = getMaintenanceById(id);
        Vehicule vehicule = vehiculeRapository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("Vehicule not found"));maintenance.setVehicule(vehicule);
        return maintenanceRepository.save(maintenance);}
    @Override
    public Maintenance unassignFromVehicule(Long idMaintenance) {
        Maintenance maintenance = maintenanceRepository.findById(idMaintenance).orElseThrow(() -> new EntityNotFoundException("Maintenance not found"));
        maintenance.setVehicule(null);
        return maintenanceRepository.save(maintenance);}
}
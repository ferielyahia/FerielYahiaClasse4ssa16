package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Maintenance;
import java.util.List;
public interface IMaintenanceService {
    Maintenance addMaintenance(Maintenance maintenance);
    Maintenance updateMaintenance(Maintenance maintenance);
    void deleteMaintenance(Long id);
    Maintenance getMaintenanceById(Long id);
    List<Maintenance> getAllMaintenances();
    Maintenance assignToVehicule(Long id, Long idVehicule);
    Maintenance unassignFromVehicule(Long idMaintenance);
}
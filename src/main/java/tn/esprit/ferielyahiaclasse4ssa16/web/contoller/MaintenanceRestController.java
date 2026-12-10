package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Maintenance;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IMaintenanceService;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Maintenance Feriel", description = "gestion: maintenances")
@RequestMapping("maintenance")
public class MaintenanceRestController {
    private final IMaintenanceService maintenanceService;
    @PostMapping("add")
    Maintenance addMaintenance(@RequestBody Maintenance maintenance) {return maintenanceService.addMaintenance(maintenance);}
    @GetMapping("get/{id}")
    Maintenance getMaintenance(@PathVariable Long id) {return maintenanceService.getMaintenanceById(id);}
    @PutMapping("{id}")
    Maintenance updateMaintenance(@RequestBody Maintenance maintenance, @PathVariable Long id) {return maintenanceService.updateMaintenance(maintenance);}
    @DeleteMapping("{id}")
    void deleteMaintenance(@PathVariable Long id) {maintenanceService.deleteMaintenance(id);}
    @GetMapping("getAll")
    List<Maintenance> getAllMaintenances() {return maintenanceService.getAllMaintenances();}
    @PutMapping("{idMaintenance}/vehicule/{idVehicule}")
    Maintenance assignToVehicule(@PathVariable Long idMaintenance, @PathVariable Long idVehicule) {return maintenanceService.assignToVehicule(idMaintenance, idVehicule);}
    @DeleteMapping("{idMaintenance}/vehicule")
    public Maintenance unassignFromVehicule(@PathVariable Long idMaintenance) {return maintenanceService.unassignFromVehicule(idMaintenance);}
}
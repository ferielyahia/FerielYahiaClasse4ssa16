package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Equipement;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IEquipementService;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Equipement Feriel", description = "gestion: equipement")
@RequestMapping("equipement")
public class EquipementRestController {
    private final IEquipementService iequipementService;
    @PostMapping("add")
    Equipement addEquipement(@RequestBody Equipement equipement) {return iequipementService.addEquipement(equipement);}
    @GetMapping("get/{id}")
    Equipement getEquipement(@PathVariable Long id) {return iequipementService.getEquipementById(id);}
    @PutMapping("{id}")
    Equipement updateEquipement(@RequestBody Equipement equipement, @PathVariable Long id) {return iequipementService.updateEquipement(equipement);}
    @DeleteMapping("{id}")
    void deleteEquipement(@PathVariable Long id) {iequipementService.deleteEquipement(id);}
    @GetMapping("getAll")
    List<Equipement> getAllEquipements() {return iequipementService.getAllEquipements();}
}

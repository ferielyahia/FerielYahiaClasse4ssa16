package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Agence;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IAgenceService;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Agence Feriel", description = "gestion: agences")
@RequestMapping("agence")
public class AgenceRestController {
    private final IAgenceService agenceService;
    @PostMapping("add")
    Agence addAgence(@RequestBody Agence agence) {return agenceService.addAgence(agence);}
    @GetMapping("{id}")
    Agence getAgenceById(@PathVariable Long id) {return agenceService.getAgenceById(id);}
    @PutMapping("{id}")
    Agence updateAgence(@RequestBody Agence agence, @PathVariable Long id) {return agenceService.updateAgence(agence);}
    @DeleteMapping("{id}")
    void deleteAgence(@PathVariable Long id) {agenceService.deleteAgence(id);}
    @GetMapping("getAll")
    List<Agence> getAllAgences() {return agenceService.getAllAgences();}
}

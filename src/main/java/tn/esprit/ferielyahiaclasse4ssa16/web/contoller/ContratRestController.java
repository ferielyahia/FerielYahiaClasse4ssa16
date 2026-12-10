package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Contrat;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IContratService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Contrat Feriel",description="Gestion: Contrats")
@RequestMapping("contrat")
public class ContratRestController {
    private final IContratService icontratService;
    @GetMapping("{id}")
    public Contrat getContratById(@PathVariable Long id) {return icontratService.getContratById(id);}
    @PostMapping
    public Contrat addContrat(@RequestBody Contrat contrat) {return icontratService.addContrat(contrat);}
    @PutMapping
    public Contrat updateContrat(@RequestBody Contrat contrat) {return icontratService.updateContrat(contrat);}
    @DeleteMapping("{id}")
    public void deleteContrat(@PathVariable Long id) {icontratService.deleteContrat(id);}
    @GetMapping
    public List<Contrat> getAllContrats() {return icontratService.getAllContrats();}
    @PutMapping("{idContrat}/reservation/{idReservation}")
    public Contrat assignToReservation(@PathVariable Long idContrat, @PathVariable Long idReservation) {return icontratService.assignToReservation(idContrat, idReservation);}
    @DeleteMapping("{idContrat}/reservation")
    public Contrat unassignFromReservation(@PathVariable Long idContrat) {return icontratService.unassignFromReservation(idContrat);}
}
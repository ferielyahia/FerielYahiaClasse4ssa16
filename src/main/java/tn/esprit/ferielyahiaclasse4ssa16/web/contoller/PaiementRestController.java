package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Paiement;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IPaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Paiement Feriel",description="gestion: Paiement")
@RequestMapping("paiement")
public class PaiementRestController {
    private final IPaiementService ipaiementService;
    @GetMapping("{id}")
    public Paiement getPaiementById(@PathVariable Long id) {return ipaiementService.getPaiementById(id);}
    @PostMapping
    public Paiement addPaiement(@RequestBody Paiement paiement) {return ipaiementService.addPaiement(paiement);}
    @PutMapping
    public Paiement updatePaiement(@RequestBody Paiement paiement) {return ipaiementService.updatePaiement(paiement);}
    @DeleteMapping("{id}")
    public void deletePaiement(@PathVariable Long id) {ipaiementService.deletePaiement(id);}
    @GetMapping
    public List<Paiement> getAllPaiements() {return ipaiementService.getAllPaiements();}
    @PutMapping("{idPaiement}/contrat/{idContrat}")
    public Paiement assignToContrat(@PathVariable Long idPaiement, @PathVariable Long idContrat) {return ipaiementService.assignToContrat(idPaiement, idContrat);}
    @DeleteMapping("{idPaiement}/contrat")
    public Paiement unassignFromContrat(@PathVariable Long idPaiement) {return ipaiementService.unassignFromContrat(idPaiement);}
}
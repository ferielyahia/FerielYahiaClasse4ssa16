package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Employe;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IEmployeService;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Employe Feriel", description = "gestion: employes")
@RequestMapping("employe")
public class EmployeRestController {
    private final IEmployeService employeService;
    @PostMapping("add")
    Employe addEmploye(@RequestBody Employe employe) {return employeService.addEmploye(employe);}
    @GetMapping("get/{id}")
    Employe getEmploye(@PathVariable Long id) {return employeService.getEmployeById(id);}
    @PutMapping("{id}")
    Employe updateEmploye(@RequestBody Employe employe, @PathVariable Long id) {return employeService.updateEmploye(employe);}
    @DeleteMapping("{id}")
    void deleteEmploye(@PathVariable Long id) {employeService.deleteEmploye(id);}
    @GetMapping("getAll")
    List<Employe> getAllEmployes() {return employeService.getAllEmployes();}
    @PutMapping("{idEmploye}/agence/{idAgence}")
    Employe assignToAgence(@PathVariable Long idEmploye, @PathVariable Long idAgence) {return employeService.assignToAgence(idEmploye, idAgence);}
    @DeleteMapping("{idEmploye}/agence")
    public Employe unassignFromAgence(@PathVariable Long idEmploye) {return employeService.unassignFromAgence(idEmploye);}
}
package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Agence;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Employe;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IAgencRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IEmployeRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IEmployeService;
import java.util.List;
@Service
@RequiredArgsConstructor
public class EmployeServices implements IEmployeService {
    private final IEmployeRepository employeRepository;
    private final IAgencRepository agencRepository;
    @Override
    public Employe addEmploye(Employe employe) {return employeRepository.save(employe);}
    @Override
    public Employe updateEmploye(Employe employe) {return employeRepository.save(employe);}
    @Override
    public void deleteEmploye(Long id) {employeRepository.deleteById(id);}
    @Override
    public Employe getEmployeById(Long id) {return employeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employe not found"));}
    @Override
    public List<Employe> getAllEmployes() {return employeRepository.findAll();}
    @Override
    public Employe assignToAgence(Long id, Long agenceId) {
        Employe employe = getEmployeById(id);
        Agence agence = agencRepository.findById(agenceId).orElseThrow(() -> new EntityNotFoundException("Agence not found"));
        employe.setAgence(agence);
        return employeRepository.save(employe);}
    @Override
    public Employe unassignFromAgence(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).orElseThrow(() -> new EntityNotFoundException("Employe not found"));
        employe.setAgence(null);
        return employeRepository.save(employe);
    }
}
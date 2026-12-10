package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Agence;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IAgencRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IAgenceService;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AgenceSevices implements IAgenceService {
    private final IAgencRepository agencRepository;
    @Override
    public Agence getAgenceById(Long id) {return agencRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));}
    @Override
    public Agence addAgence(Agence agence) {return agencRepository.save(agence);}
    @Override
    public Agence updateAgence(Agence agence) {return agencRepository.save(agence);}
    @Override
    public void deleteAgence(Long id) {agencRepository.deleteById(id);}
    @Override
    public List<Agence> getAllAgences() {return agencRepository.findAll();}
}

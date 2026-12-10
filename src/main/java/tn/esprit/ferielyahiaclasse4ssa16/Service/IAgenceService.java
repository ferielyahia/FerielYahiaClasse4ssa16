package tn.esprit.ferielyahiaclasse4ssa16.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Agence;
import java.util.List;
public interface IAgenceService {
    Agence getAgenceById(Long id);
    Agence addAgence(Agence agence);
    Agence updateAgence(Agence agence);
    void deleteAgence(Long id);
    List<Agence> getAllAgences();
}

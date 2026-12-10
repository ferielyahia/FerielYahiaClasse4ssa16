package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Equipement;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IEquipementRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IEquipementService;
import java.util.List;
@Service
@AllArgsConstructor
public class EquipementServices implements IEquipementService{
    private final IEquipementRepository equipementRepository;
    @Override
    public Equipement getEquipementById(Long id) {return null;}
    @Override
    public Equipement addEquipement(Equipement equipement) {return null;}
    @Override
    public Equipement updateEquipement(Equipement equipement) {return null;}
    @Override
    public void deleteEquipement(Long id) {}
    @Override
    public List<Equipement> getAllEquipements() {return equipementRepository.findAll();}
    @Override
    public Equipement assigneToEquipement(Equipement equipement) {return null;}
}

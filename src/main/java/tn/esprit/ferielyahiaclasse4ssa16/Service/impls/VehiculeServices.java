package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.*;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IAgencRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IEquipementRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IVehiculeRapository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IVehiculeServices;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeRequestDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeResponseDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeResumeDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {
    private final IVehiculeRapository ivehiculeRapository;
    private final IAgencRepository iagencRepository;
    private final IEquipementRepository iequipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    @Transactional
    public VehiculeResponseDTO addVehicule(VehiculeRequestDTO dto) {
        Agence agence = iagencRepository.findById(dto.agenceId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Agence not found"));
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehicule.setAgence(agence);
        Vehicule savedVehicule = ivehiculeRapository.save(vehicule);
        return vehiculeMapper.toDto(savedVehicule);
    }

    @Override
    public Vehicule updateVehicule(Long id ,Vehicule vehicule) {
        return ivehiculeRapository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        ivehiculeRapository.deleteById(id);
    }

    @Transactional
    @Override
    public VehiculeResponseDTO getVehiculeById(Long id) {

        Vehicule vehicule = ivehiculeRapository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Vehicule not found"));

        return vehiculeMapper.toDto(vehicule);
    }
    @Override
    public List<Vehicule> findAll() {
        return ivehiculeRapository.findAll();
    }

    @Override
    public Vehicule assignToAgence(Long id, Long agenceId) {
        Vehicule vehicule = ivehiculeRapository.findById(id).orElseThrow(()-> new EntityNotFoundException("not found"));
        Agence agence = iagencRepository.findById(agenceId).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule assignToEquipement(Long id, Long idEquipement) {
        Vehicule vehicule = ivehiculeRapository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        Equipement equipement= iequipementRepository.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().add(equipement);return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule unassignFromAgence(Long idVehicule) {
        Vehicule vehicule = ivehiculeRapository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("Vehicule not found"));
        vehicule.setAgence(null);
        return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule unassignFromEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = ivehiculeRapository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("Vehicule not found"));
        Equipement equipement = iequipementRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("Equipement not found"));
        vehicule.getEquipements().remove(equipement);
        return ivehiculeRapository.save(vehicule);}

    @Override
    public Vehicule addVehiculeAndAssigneToAgence(Vehicule vehicule , Long idAgence){
        Agence agence = iagencRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("Not found"));
        vehicule.setAgence(agence);
        return ivehiculeRapository.save(vehicule);}

    @Override
    public List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie) {
        return ivehiculeRapository.findByCategorie(categorie);
    }


    @Override
    public List<Vehicule> getVehiculeParCategorieAndTarifJournalier(CategorieVehicule categorie,BigDecimal min,BigDecimal max) {
        return ivehiculeRapository.findByCategorieAndTarifJournalierBetween(categorie,min,max);
    }

    @Override
    public List<Vehicule> afficherVehiculeReserves(String Email) {
        return ivehiculeRapository.afficherVehiculeReserves(Email);
    }


    @Override
    public List<VehiculeResumeDTO> findByMarque(String marque) {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByMarque(marque));}

    @Override
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByCategorieAndStatut(categorie, statut));}

    @Override
    public List<VehiculeResumeDTO> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max) {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));}

    @Override
    public List<VehiculeResumeDTO> findByModeleContainingIgnoreCase(String motCle) {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByModeleContainingIgnoreCase(motCle));}

    @Override
    public List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories) {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByCategorieIn(categories));}

    @Override
    public boolean existsByImmatriculation(String immatriculation) {return ivehiculeRapository.existsByImmatriculation(immatriculation);}

    @Override
    public long countByStatut(StatutVehicule statut) {return ivehiculeRapository.countByStatut(statut);}

    @Override
    public List<VehiculeResumeDTO> findTop3ByOrderByTarifJournalierAsc() {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findTop3ByOrderByTarifJournalierAsc());}

    @Override
    public List<VehiculeResumeDTO> findByAgence_IdAgence(Long agenceId) {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByAgence_IdAgence(agenceId));}

    @Override
    public List<VehiculeResumeDTO> findByAgenceIsNull() {return vehiculeMapper.toResumeDtoList(ivehiculeRapository.findByAgenceIsNull());}


    @Override
    public List<Vehicule> findByVilleAgence(String ville) {
        return ivehiculeRapository.findByVilleAgence(ville);
    }

    @Override
    public List<Vehicule> findByEquipement(String libelle) {
        return ivehiculeRapository.findByEquipement(libelle);
    }

    @Override
    public List<Vehicule> findAvecAuMoinsNEquipements(long n) {
        return ivehiculeRapository.findAvecAuMoinsNEquipements(n);
    }

    @Override
    public List<Vehicule> findReservesParClient(Long clientId) {
        return ivehiculeRapository.findReservesParClient(clientId);
    }

    @Override
    public List<Vehicule> findJamaisReserves() {
        return ivehiculeRapository.findJamaisReserves();
    }

    @Override
    public List<Vehicule> findEnMaintenanceLe(LocalDate date) {
        return ivehiculeRapository.findEnMaintenanceLe(date);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Vehicule> findByIdAvecEquipements(Long id) {
        return ivehiculeRapository.findByIdAvecEquipements(id);
    }

    @Override
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return ivehiculeRapository.compterParAgence();
    }


    @Scheduled(cron ="0 30 8 * * 1")
    @Override
    public void Alert() {log.info("Alert Planifie");}

}

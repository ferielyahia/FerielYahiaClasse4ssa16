
package tn.esprit.ferielyahiaclasse4ssa16.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Equipement;

import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeRequestDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeResponseDTO;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    // 1. Entité -> DTO détaillé
    @Mapping(target = "idVehicule", source = "idVehicule")
    @Mapping(target = "agenceNom", source = "agence.nom")
    @Mapping(target = "equipements", source = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    // 2. Entité -> DTO résumé
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    // 3. DTO -> Entité
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    // 4. Conversion Equipement -> String
    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}

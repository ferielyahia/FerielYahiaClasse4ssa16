package tn.esprit.ferielyahiaclasse4ssa16.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Vehicule;
import tn.esprit.ferielyahiaclasse4ssa16.web.dto.VehiculeDTO;

    @Mapper(componentModel = "spring")
    public interface VehiculeMapper {
        @Mapping(source="immatriculation",target="immatriculation")
        @Mapping(source="marque",target="marque")
        @Mapping(source="modele",target="modele")
        @Mapping(source="tarifJournalier",target="tarifJournalier")
        @Mapping(source="agence.nom",target="nomAgence")
        VehiculeDTO toDto(Vehicule vehicule);

    }

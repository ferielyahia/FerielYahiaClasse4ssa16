
package tn.esprit.ferielyahiaclasse4ssa16.web.dto;

import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) {}

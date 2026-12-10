package tn.esprit.ferielyahiaclasse4ssa16.web.dto;

import tn.esprit.ferielyahiaclasse4ssa16.Domain.CategorieVehicule;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record VehiculeRequestDTO(

        @NotBlank(message = "L'immatriculation est obligatoire")
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire")
        String marque,

        @NotBlank(message = "Le modèle est obligatoire")
        String modele,

        @NotNull(message = "La catégorie est obligatoire")
        CategorieVehicule categorie,

        @NotNull(message = "Le tarif journalier est obligatoire")
        @DecimalMin(value = "0.01", message = "Le tarif doit être supérieur à zéro")
        BigDecimal tarifJournalier,

        @NotNull(message = "L'agence est obligatoire")
        @Positive(message = "L'identifiant de l'agence doit être positif")
        Long agenceId

) {}
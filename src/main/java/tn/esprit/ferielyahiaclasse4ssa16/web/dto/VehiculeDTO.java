package tn.esprit.ferielyahiaclasse4ssa16.web.dto;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
@Getter
@Setter
public class VehiculeDTO {
    private String immatriculation;
    private String marque;
    private String modele;
    private BigDecimal tarifJournalier;
    private String nomAgence;
}

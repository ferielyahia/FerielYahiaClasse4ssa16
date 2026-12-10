package tn.esprit.ferielyahiaclasse4ssa16.Domain;
import ch.qos.logback.core.boolex.EvaluationException;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;
    @Column(nullable = false, unique = true, length = 20)
    String immatriculation;
    @Column(nullable = false, length = 50)
    String marque;
    @Column(nullable = false, length = 50)
    String modele;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false, length = 20)
    CategorieVehicule categorie;
    @Column(nullable = false, precision = 10, scale = 2)
    BigDecimal tarifJournalier;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false, length = 20)
    StatutVehicule statut;
    @JsonBackReference
    @ManyToOne
    Agence agence;
    @Builder.Default
    @ManyToMany(cascade = CascadeType.PERSIST)
    Set<Equipement> equipements = new HashSet<>();
    @OneToMany(mappedBy="vehicule")
    Set<Reservation> reservations;
}
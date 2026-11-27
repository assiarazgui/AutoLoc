package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    private Long idVehicule;

    @NotNull(message = "L'immatriculation est obligatoire")
    private String immatriculation;

    @NotNull(message = "La marque est obligatoire")
    private String marque;

    @NotNull(message = "Le modèle est obligatoire")
    private String modele;

    @NotNull(message = "La catégorie est obligatoire")
    private CategorieVehicule categorie;

    @NotNull(message = "Le tarif journalier est obligatoire")
    @Positive(message = "Le tarif doit être supérieur à zéro")
    private BigDecimal tarifJournalier;

    @NotNull(message = "Le statut est obligatoire")
    private StatutVehicule statut;

    private Long idAgence;
}
package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.atos.alif.enums.ModePaiement;
//import net.atos.alif.enums.NatureFacture;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaisieFactureDTO {

    private String numeroFacture;

    private LocalDate datePaiement;

    private LocalDate dateEcheance;

    private ModePaiement modePaiement; // "ESPECES", "CHEQUE", "VIREMENT", etc.

    private String motifPaiement;

    private String periodeConcernee;

    private String description;

    //private NatureFacture natureFacture; // "NORMALE", "AVOIR", "ACOMPTE"
    private String natureFacture;

    private Integer quantite;

    private BigDecimal prixUnitaire;

    private BigDecimal total;

    private BigDecimal reliquat;
}
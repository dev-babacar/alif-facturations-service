package net.atos.alif.session.validators;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.InformationsGeneralesDTO;
import net.atos.alif.dto.SaisieFactureDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class FactureValidationService {

    /**
     * Validations métier spécifiques pour les informations générales
     */
    public List<String> validerInformationsGeneralesMetier(InformationsGeneralesDTO informations) {
        List<String> erreurs = new ArrayList<>();

        // Validation business : Matricule cohérent avec l'année
        if (informations.getMatriculeApprenant() != null) {
            String anneeMatricule = informations.getMatriculeApprenant().substring(1, 3);
            int currentYear = LocalDate.now().getYear() % 100;

            if (Integer.parseInt(anneeMatricule) > currentYear + 1) {
                erreurs.add("Le matricule semble être d'une année future invalide");
            }
        }

/*        // ✅ Validation spécifique à la nature de facture
        if (informations.getNatureFacture() != null) {
            switch (informations.getNatureFacture()) {
                case INSCRIPTION:
                    // Validation spécifique pour les inscriptions
                    if (informations.getNiveau() == null || informations.getClasse() == null) {
                        erreurs.add("Le niveau et la classe sont obligatoires pour une inscription");
                    }
                    break;
                case MENSUALITE:
                    // Validation spécifique pour les mensualités
                    if (informations.getProgramme() == null) {
                        erreurs.add("Le programme est obligatoire pour une mensualité");
                    }
                    break;
                case MANUEL:
                    // Validation moins stricte pour les factures manuelles
                    break;
                case AUTRE:
                    // Pas de validation spécifique
                    break;
            }
        }*/

        // ✅ VALIDATION avec String au lieu d'enum :
        if (informations.getNatureFacture() != null) {
            String natureFacture = informations.getNatureFacture();

            if ("INSCRIPTION".equals(natureFacture)) {
                // Validation spécifique pour les inscriptions
                if (informations.getNiveau() == null || informations.getClasse() == null) {
                    erreurs.add("Le niveau et la classe sont obligatoires pour une inscription");
                }
            } else if ("MENSUALITE".equals(natureFacture)) {
                // Validation spécifique pour les mensualités
                if (informations.getProgramme() == null) {
                    erreurs.add("Le programme est obligatoire pour une mensualité");
                }
            } else if ("MANUEL".equals(natureFacture)) {
                // Validation moins stricte pour les factures manuelles
            } else if ("AUTRE".equals(natureFacture)) {
                // Pas de validation spécifique
            }
        }

        // Validation cohérence niveau/classe/programme
        if (informations.getNiveau() != null && informations.getClasse() != null) {
            if (!validationNiveauClasseCoherents(informations.getNiveau(), informations.getClasse())) {
                erreurs.add("Le niveau et la classe sélectionnés ne sont pas cohérents");
            }
        }

        return erreurs;
    }

    /**
     * Validations métier spécifiques pour la saisie facture
     */
    public List<String> validerSaisieFactureMetier(SaisieFactureDTO saisieFacture) {
        List<String> erreurs = new ArrayList<>();

        // Validation dates cohérentes
        if (saisieFacture.getDatePaiement() != null && saisieFacture.getDateEcheance() != null) {
            if (saisieFacture.getDateEcheance().isBefore(saisieFacture.getDatePaiement())) {
                erreurs.add("La date d'échéance ne peut pas être antérieure à la date de paiement");
            }

            // Validation délai maximum (ex: 6 mois)
            if (saisieFacture.getDateEcheance().isAfter(saisieFacture.getDatePaiement().plusMonths(6))) {
                erreurs.add("La date d'échéance ne peut pas dépasser 6 mois après le paiement");
            }
        }

        // Validation spécifique selon la nature de facture
/*        if (saisieFacture.getNatureFacture() != null) {
            switch (saisieFacture.getNatureFacture()) {
                case INSCRIPTION:
                    // Validations spécifiques pour inscription
                    if (saisieFacture.getPrixUnitaire() != null &&
                            saisieFacture.getPrixUnitaire().compareTo(java.math.BigDecimal.valueOf(10000)) < 0) {
                        erreurs.add("Le montant d'inscription ne peut pas être inférieur à 10,000 FCFA");
                    }
                    break;
                case MENSUALITE:
                    // Validations spécifiques pour mensualité
                    if (saisieFacture.getPeriodeConcernee() == null || saisieFacture.getPeriodeConcernee().trim().isEmpty()) {
                        erreurs.add("La période concernée est obligatoire pour une mensualité");
                    }
                    break;
                case MANUEL:
                    // Validation moins stricte pour factures manuelles
                    break;
                case AUTRE:
                    // Description obligatoire pour "AUTRE"
                    if (saisieFacture.getDescription() == null || saisieFacture.getDescription().trim().isEmpty()) {
                        erreurs.add("La description est obligatoire pour une facture de type 'AUTRE'");
                    }
                    break;
            }
        }*/

        // ✅ NOUVEAU CODE avec String :
        if (saisieFacture.getNatureFacture() != null) {
            String natureFacture = saisieFacture.getNatureFacture();

            if ("INSCRIPTION".equals(natureFacture)) {
                // Validations spécifiques pour inscription
                if (saisieFacture.getPrixUnitaire() != null &&
                        saisieFacture.getPrixUnitaire().compareTo(java.math.BigDecimal.valueOf(10000)) < 0) {
                    erreurs.add("Le montant d'inscription ne peut pas être inférieur à 10,000 FCFA");
                }
            } else if ("MENSUALITE".equals(natureFacture)) {
                // Validations spécifiques pour mensualité
                if (saisieFacture.getPeriodeConcernee() == null || saisieFacture.getPeriodeConcernee().trim().isEmpty()) {
                    erreurs.add("La période concernée est obligatoire pour une mensualité");
                }
            } else if ("MANUEL".equals(natureFacture)) {
                // Validation moins stricte pour factures manuelles
            } else if ("AUTRE".equals(natureFacture)) {
                // Description obligatoire pour "AUTRE"
                if (saisieFacture.getDescription() == null || saisieFacture.getDescription().trim().isEmpty()) {
                    erreurs.add("La description est obligatoire pour une facture de type 'AUTRE'");
                }
            }
        }


        // Validation business : Mode de paiement vs montant
        if (saisieFacture.getModePaiement() != null && saisieFacture.getTotal() != null) {
            switch (saisieFacture.getModePaiement()) {
                case CASH:
                    if (saisieFacture.getTotal().compareTo(java.math.BigDecimal.valueOf(500000)) > 0) {
                        erreurs.add("Les paiements en espèces ne peuvent pas dépasser 500,000 FCFA");
                    }
                    break;
                case ORANGE_MONEY:
                case WAVE:
                    if (saisieFacture.getTotal().compareTo(java.math.BigDecimal.valueOf(2000000)) > 0) {
                        erreurs.add("Les paiements mobile money ne peuvent pas dépasser 2,000,000 FCFA");
                    }
                    break;
                default:
                    // Pas de limite pour CHEQUE et PAYPAL
                    break;
            }
        }

        // Validation reliquat cohérent
        if (saisieFacture.getReliquat() != null && saisieFacture.getTotal() != null) {
            if (saisieFacture.getReliquat().compareTo(saisieFacture.getTotal()) > 0) {
                erreurs.add("Le reliquat ne peut pas être supérieur au total");
            }
        }

        return erreurs;
    }

    /**
     * Validation de cohérence niveau/classe (logique métier)
     */
    private boolean validationNiveauClasseCoherents(String niveau, String classe) {
        // Logique métier : par exemple, "L1" ne peut pas être avec "Master"
        if (niveau.startsWith("L") && classe.toLowerCase().contains("master")) {
            return false;
        }
        if (niveau.startsWith("M") && classe.toLowerCase().contains("licence")) {
            return false;
        }
        return true;
    }
}
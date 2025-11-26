package net.atos.alif.session.mappers;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.clients.ApprenantFeignClient;
import net.atos.alif.clients.DeviseFeignClient;
import net.atos.alif.clients.dto.ApprenantDTO;
import net.atos.alif.clients.dto.DeviseDTO;
import net.atos.alif.dto.FactureCreationSessionDTO;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.dto.InformationsGeneralesDTO;
import net.atos.alif.dto.SaisieFactureDTO;
import net.atos.alif.enums.ModeGeneration;
import net.atos.alif.enums.NatureFacture;
import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;

@Component
@Slf4j
public class SessionToFactureMapper {

    // ✅ AJOUTER CES LIGNES :
    @Autowired
    private ApprenantFeignClient apprenantClient;

    @Autowired
    private DeviseFeignClient deviseFeignClient;

    /**
     * Convertir une session complète en FactureDTO pour persistance
     */
    public FactureDTO sessionToFactureDTO(FactureCreationSessionDTO session) {
        if (session == null || session.getInformationsGenerales() == null || session.getSaisieFacture() == null) {
            throw new IllegalArgumentException("Session incomplète pour la conversion en FactureDTO");
        }

        InformationsGeneralesDTO infos = session.getInformationsGenerales();
        SaisieFactureDTO saisie = session.getSaisieFacture();

        FactureDTO factureDTO = new FactureDTO();

        // Données de base de la facture
        factureDTO.setNumero(saisie.getNumeroFacture());
        factureDTO.setMontant(saisie.getTotal());
        factureDTO.setRemise(BigDecimal.ZERO); // Par défaut, pas de remise dans le workflow de création

        // ✅ CONVERSION String → Enum pour natureFacture
        factureDTO.setNatureFacture(convertNatureFacture(saisie.getNatureFacture()));

        // Mode génération et statuts
        factureDTO.setModeGeneration(ModeGeneration.MANUEL); // Création manuelle via interface
        factureDTO.setStatutFacture(StatutFacture.ECHUE); // Facture émise
        factureDTO.setStatutPaiement(determinerStatutPaiement(saisie)); // Basé sur le reliquat

        // Dates
        factureDTO.setDateEmission(convertToDate(saisie.getDatePaiement()));
        factureDTO.setDateEcheance(convertToDate(saisie.getDateEcheance()));
        factureDTO.setDateSuppression(null); // Pas supprimée

        // Relations (Foreign Keys)
        factureDTO.setApprenantId(extraireApprenantId(infos.getMatriculeApprenant()));
        factureDTO.setDeviseId(obtenirIdDeviseFCFA()); // ID devise par défaut (FCFA = 1)

        // Champs calculés pour la gestion des paiements
        factureDTO.setMontantTotalPercu(calculerMontantPercu(saisie));
        factureDTO.setReliquat(saisie.getReliquat());

        return factureDTO;
    }

    /**
     * Conversion String → NatureFacture enum
     */
    private NatureFacture convertNatureFacture(String natureString) {
        if (natureString == null) {
            return NatureFacture.AUTRE; // Valeur par défaut
        }

        switch (natureString.toUpperCase()) {
            case "INSCRIPTION":
                return NatureFacture.INSCRIPTION;
            case "MENSUALITE":
                return NatureFacture.MENSUALITE;
            case "MANUEL":
                return NatureFacture.MANUEL;
            case "AUTRE":
                return NatureFacture.AUTRE;
            default:
                return NatureFacture.AUTRE;
        }
    }

    /**
     * Déterminer le statut de paiement basé sur le reliquat
     */
    private StatutPaiement determinerStatutPaiement(SaisieFactureDTO saisie) {
        if (saisie.getReliquat() == null || saisie.getTotal() == null) {
            return StatutPaiement.NON_PAYE;
        }

        BigDecimal reliquat = saisie.getReliquat();
        BigDecimal total = saisie.getTotal();

        if (reliquat.compareTo(BigDecimal.ZERO) == 0) {
            return StatutPaiement.PAYE; // Entièrement payé
        } else if (reliquat.compareTo(total) < 0) {
            return StatutPaiement.EN_COURS; // Paiement partiel
        } else {
            return StatutPaiement.NON_PAYE; // Pas de paiement
        }
    }

    /**
     * Calculer le montant perçu (total - reliquat)
     */
    private BigDecimal calculerMontantPercu(SaisieFactureDTO saisie) {
        if (saisie.getTotal() == null || saisie.getReliquat() == null) {
            return BigDecimal.ZERO;
        }
        return saisie.getTotal().subtract(saisie.getReliquat());
    }

    /**
     * Extraire l'ID apprenant depuis le matricule (via Feign Client)
     * À implémenter selon votre logique métier
     */
    private Long extraireApprenantId(String matricule) {
        log.info("🔍 Extraction ID apprenant pour matricule : {}", matricule);

        try {
            ApprenantDTO apprenant = apprenantClient.findApprenantByMatricule(matricule).getBody();

            log.info("📋 Résultat apprenant: {}", apprenant);

            if (apprenant != null) {
                // ✅ UTILISER personneId au lieu de getId()
                Long personneId = apprenant.getPersonneId();
                log.info("✅ Apprenant trouvé : PersonneId={}, Matricule={}",
                        personneId, apprenant.getMatricule());

                if (personneId == null) {
                    log.error("❌ apprenant.getPersonneId() est NULL !");
                    throw new IllegalStateException("PersonneId apprenant est null");
                }

                return personneId; // ← Retourner personneId (27)
            } else {
                log.error("❌ apprenantClient retourne null pour matricule: {}", matricule);
                throw new IllegalStateException("ApprenantDTO est null");
            }
        } catch (Exception e) {
            log.error("❌ Exception complète: ", e);
            throw new IllegalStateException("Erreur recherche apprenant", e);
        }
    }

    // ✅ Version avec appel Feign qui va marcher maintenant
    private Long obtenirIdDeviseFCFA() {
        try {
            log.info("🔍 Recherche devise FCFA");
            DeviseDTO devise = deviseFeignClient.findDeviseById(1L).getBody();
            if (devise != null) {
                log.info("✅ Devise FCFA trouvée - ID: 1, Code: {}", devise.getCode());
                return 1L;
            }
        } catch (Exception e) {
            log.warn("⚠️ Erreur devise: {}", e.getMessage());
        }
        return 1L; // Fallback
    }

    /**
     * Conversion LocalDate → Date pour JPA
     */
    private Date convertToDate(java.time.LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return java.sql.Date.valueOf(localDate);
    }
}
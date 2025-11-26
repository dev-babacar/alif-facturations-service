package net.atos.alif.session;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.FactureCreationSessionDTO;
import net.atos.alif.dto.InformationsGeneralesDTO;
import net.atos.alif.dto.SaisieFactureDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/factures/creation")
@Slf4j
public class FactureCreationController {

    @Autowired
    private FactureSessionService sessionService;

    @Autowired
    private FactureCreationService factureCreationService;

    // ÉTAPE 0 : Initialisation
    @PostMapping("/initialiser")
    public ResponseEntity<Map<String, Object>> initialiserCreation() {
        String sessionId = sessionService.creerNouvelleSession();

        Map<String, Object> response = new HashMap<>();
        response.put("sessionId", sessionId);
        response.put("etapeCourante", "ETAPE_1");
        response.put("message", "Session de création initialisée avec succès");

        log.info("Nouvelle session de création initialisée : {}", sessionId);
        return ResponseEntity.ok(response);
    }

    //Recherche apprenant par matricule
    @GetMapping("/{sessionId}/apprenants/{matricule}")
    public ResponseEntity<Map<String, Object>> rechercherApprenant(
            @PathVariable String sessionId,
            @PathVariable String matricule) {

        log.info("🔍 Recherche apprenant - SessionId: {}, Matricule: {}", sessionId, matricule);

        // Vérifier que la session existe
        boolean sessionExiste = sessionService.sessionExiste(sessionId);
        log.info("📋 Session existe : {}", sessionExiste);

        if (!sessionExiste) {
            log.warn("❌ Session non trouvée : {}", sessionId);
            return ResponseEntity.notFound().build();
        }

        log.info("✅ Session OK, appel du service...");
        Map<String, Object> result = factureCreationService.recupererInfosApprenant(matricule);
        log.info("📋 Résultat service : {}", result);

        return ResponseEntity.ok(result);
    }

    //Récupérer données académiques
/*    @GetMapping("/{sessionId}/donnees-academiques")
    public ResponseEntity<Map<String, Object>> getDonneesAcademiques(@PathVariable String sessionId) {

        log.info("🔍 Récupération données académiques - SessionId: {}", sessionId);

        // Vérifier que la session existe
        if (!sessionService.sessionExiste(sessionId)) {
            log.warn("❌ Session non trouvée : {}", sessionId);
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> result = factureCreationService.recupererDonneesAcademiques();
        return ResponseEntity.ok(result);
    }*/

    //Récupérer données académiques
    @GetMapping("/{sessionId}/donnees-academiques")
    public ResponseEntity<Map<String, Object>> getDonneesAcademiques(@PathVariable String sessionId) {
        try {
            log.info("📥 Récupération données académiques pour session: {}", sessionId);

            // ✅ MÊME APPEL qu'avant - RIEN ne change dans votre controller !
            Map<String, Object> result = factureCreationService.recupererDonneesAcademiques();

            if ("SUCCESS".equals(result.get("status"))) {
                log.info("📤 Données académiques retournées pour session: {}", sessionId);
                return ResponseEntity.ok(result);
            } else {
                log.warn("⚠️ Erreur récupération données: {}", result.get("message"));
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
            }

        } catch (Exception ex) {
            log.error("❌ Erreur controller données académiques: {}", ex.getMessage(), ex);

            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Erreur technique");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    // Statut de la session
    @GetMapping("/{sessionId}/status")
    public ResponseEntity<Map<String, Object>> getStatusSession(@PathVariable String sessionId) {
        FactureCreationSessionDTO session = sessionService.recupererSession(sessionId);

        if (session == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> status = new HashMap<>();
        status.put("sessionId", sessionId);
        status.put("etapeCourante", session.getEtapeCourante());
        status.put("dateCreation", session.getDateCreation());
        status.put("derniereModification", session.getDerniereModification());
        status.put("informationsGeneralesCompletes", session.getInformationsGenerales() != null);
        status.put("saisieFactureComplete", session.getSaisieFacture() != null);

        return ResponseEntity.ok(status);
    }

    // ÉTAPE 1 avec enrichissement automatique + LOGGING TEMPORAIRE
    @PostMapping("/{sessionId}/etape1")
    public ResponseEntity<Map<String, Object>> sauvegarderEtape1(
            @PathVariable String sessionId,
            @RequestBody InformationsGeneralesDTO informations) {

        // ✅ LOGS DE DIAGNOSTIC - AJOUTEZ CES LIGNES :
        log.info("🔍 Sauvegarde étape 1 - SessionId: {}, Matricule: {}", sessionId, informations.getMatriculeApprenant());
        log.info("📋 NatureFacture reçue: {}", informations.getNatureFacture());
        log.info("📋 NatureFacture est null ? {}", informations.getNatureFacture() == null);
        log.info("📋 Données complètes reçues: {}", informations);

        try {
            Map<String, Object> result = factureCreationService.validerEtEnrichirInformationsGenerales(sessionId, informations);

            // ✅ LOG DU RÉSULTAT :
            log.info("📋 Résultat validation: {}", result.get("status"));
            if ("VALIDATION_ERROR".equals(result.get("status"))) {
                log.warn("❌ Erreurs de validation: {}", result.get("erreurs"));
            }

            if ("SUCCESS".equals(result.get("status"))) {
                return ResponseEntity.ok(result);
            } else if ("VALIDATION_ERROR".equals(result.get("status"))) {
                return ResponseEntity.badRequest().body(result);
            } else {
                return ResponseEntity.status(500).body(result);
            }

        } catch (Exception e) {
            log.error("❌ ERREUR dans contrôleur étape 1: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Erreur interne: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    // ÉTAPE 2 : Saisie de la facture
    @PostMapping("/{sessionId}/etape2")
    public ResponseEntity<Map<String, Object>> sauvegarderEtape2(
            @PathVariable String sessionId,
            @RequestBody SaisieFactureDTO saisieFacture) {

        // ✅ LOGS DE DIAGNOSTIC
        log.info("🔍 Sauvegarde étape 2 - SessionId: {}, NumeroFacture: {}",
                sessionId, saisieFacture.getNumeroFacture());
        log.info("📋 ModePaiement reçu: {}", saisieFacture.getModePaiement());
        log.info("📋 NatureFacture reçue: {}", saisieFacture.getNatureFacture());
        log.info("📋 Montant: {} FCFA, Quantité: {}",
                saisieFacture.getPrixUnitaire(), saisieFacture.getQuantite());
        log.info("📋 Données complètes reçues: {}", saisieFacture);

        try {
            Map<String, Object> result = factureCreationService.validerEtSauvegarderEtape2(sessionId, saisieFacture);

            // ✅ LOG DU RÉSULTAT
            log.info("📋 Résultat validation étape 2: {}", result.get("status"));
            if ("VALIDATION_ERROR".equals(result.get("status"))) {
                log.warn("❌ Erreurs de validation étape 2: {}", result.get("erreurs"));
            }

            if ("SUCCESS".equals(result.get("status"))) {
                return ResponseEntity.ok(result);
            } else if ("VALIDATION_ERROR".equals(result.get("status"))) {
                return ResponseEntity.badRequest().body(result);
            } else {
                return ResponseEntity.status(500).body(result);
            }

        } catch (Exception e) {
            log.error("❌ ERREUR dans contrôleur étape 2: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Erreur interne: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }


    // ÉTAPE 3 : Finalisation de la facture
    @PostMapping("/{sessionId}/etape3/finaliser")
    public ResponseEntity<Map<String, Object>> finaliserFacture(@PathVariable String sessionId) {

        log.info("🏁 Finalisation facture - SessionId: {}", sessionId);

        try {
            Map<String, Object> result = factureCreationService.finaliserCreationFacture(sessionId);

            log.info("📋 Résultat finalisation: {}", result.get("status"));

            if ("SUCCESS".equals(result.get("status"))) {
                log.info("✅ Facture finalisée avec succès: {}", result.get("numeroFacture"));
                return ResponseEntity.ok(result);
            } else if ("VALIDATION_ERROR".equals(result.get("status"))) {
                log.warn("❌ Erreurs lors de la finalisation: {}", result.get("erreurs"));
                return ResponseEntity.badRequest().body(result);
            } else {
                return ResponseEntity.status(500).body(result);
            }

        } catch (Exception e) {
            log.error("❌ ERREUR dans finalisation facture: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Erreur lors de la finalisation: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/{sessionId}/facture-finalisee")
    public ResponseEntity<Map<String, Object>> recupererFactureFinalisee(@PathVariable String sessionId) {

        log.info("🔍 Récupération facture finalisée - SessionId: {}", sessionId);

        try {
            Map<String, Object> result = factureCreationService.recupererFactureFinalisee(sessionId);

            if ("SUCCESS".equals(result.get("status"))) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.badRequest().body(result);
            }

        } catch (Exception e) {
            log.error("❌ ERREUR récupération facture finalisée: {}", e.getMessage(), e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Erreur lors de la récupération: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    // Suppression de session
    @DeleteMapping("/{sessionId}")
    public ResponseEntity<Void> supprimerSession(@PathVariable String sessionId) {
        sessionService.supprimerSession(sessionId);
        return ResponseEntity.noContent().build();
    }
}
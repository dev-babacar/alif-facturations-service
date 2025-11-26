package net.atos.alif.session;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.clients.*;
import net.atos.alif.clients.dto.*;
import net.atos.alif.dto.FactureCreationSessionDTO;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.dto.InformationsGeneralesDTO;
import net.atos.alif.services.FactureService;
import net.atos.alif.session.mappers.SessionToFactureMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
//import net.atos.alif.enums.NatureFacture;

import net.atos.alif.session.validators.FactureValidationService;
import net.atos.alif.dto.SaisieFactureDTO;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
@Slf4j
public class FactureCreationService {

    @Autowired
    private FactureSessionService sessionService;

    @Autowired
    private ApprenantFeignClient apprenantClient;

    @Autowired
    private ClasseFeignClient classeClient;

    @Autowired
    private PersonneFeignClient personneClient;

    @Autowired
    private ProgrammeFeignClient programmeClient;

    @Autowired
    private NiveauFeignClient niveauClient;

    @Autowired
    private FactureValidationService validationService;

    @Autowired
    private Validator validator; // Bean de validation Java

    @Autowired
    private FactureService factureService; // Service de persistance existant

    @Autowired
    private SessionToFactureMapper sessionMapper;

    /**
     * Valider avec annotations + règles métier
     */
    private List<String> validerAvecAnnotations(Object dto) {
        List<String> erreurs = new ArrayList<>();

        Set<ConstraintViolation<Object>> violations = validator.validate(dto);
        for (ConstraintViolation<Object> violation : violations) {
            erreurs.add(violation.getMessage());
        }

        return erreurs;
    }

    /**
     * Valider et sauvegarder l'étape 2 (saisie facture)
     */
    public Map<String, Object> validerEtSauvegarderEtape2(String sessionId, SaisieFactureDTO saisieFacture) {
        Map<String, Object> result = new HashMap<>();
        List<String> erreurs = new ArrayList<>();

        try {
            // Récupérer la session
            FactureCreationSessionDTO session = sessionService.recupererSession(sessionId);
            if (session == null) {
                result.put("status", "ERROR");
                result.put("message", "Session non trouvée");
                return result;
            }

            // Vérifier qu'on est bien à l'étape 2
            if (!"ETAPE_2".equals(session.getEtapeCourante())) {
                result.put("status", "ERROR");
                result.put("message", "Étape 2 non accessible. Étape courante : " + session.getEtapeCourante());
                return result;
            }

            // 1. Validations par annotations
            erreurs.addAll(validerAvecAnnotations(saisieFacture));

            // 2. Validations métier spécifiques
            erreurs.addAll(validationService.validerSaisieFactureMetier(saisieFacture));

            // 3. Enrichissement automatique si validations OK
            if (erreurs.isEmpty()) {
                // Génération automatique du numéro de facture si vide
                if (saisieFacture.getNumeroFacture() == null || saisieFacture.getNumeroFacture().trim().isEmpty()) {
                    String numeroFacture = genererNumeroFacture(session.getInformationsGenerales(), saisieFacture);
                    saisieFacture.setNumeroFacture(numeroFacture);
                    log.info("📄 Numéro facture généré automatiquement : {}", numeroFacture);
                }

                // Calcul automatique du total
                if (saisieFacture.getQuantite() != null && saisieFacture.getPrixUnitaire() != null) {
                    BigDecimal total = saisieFacture.getPrixUnitaire()
                            .multiply(BigDecimal.valueOf(saisieFacture.getQuantite()));
                    saisieFacture.setTotal(total);
                    log.info("💰 Total calculé automatiquement : {} FCFA", total);
                }

                // Nature facture par défaut
/*                if (saisieFacture.getNatureFacture() == null) {
                    saisieFacture.setNatureFacture(NatureFacture.MANUEL);  // Par défaut pour saisie manuelle
                }*/

                if (saisieFacture.getNatureFacture() == null || saisieFacture.getNatureFacture().trim().isEmpty()) {
                    saisieFacture.setNatureFacture("MANUEL");  // ← String au lieu d'enum
                }

                // Sauvegarder
                session.setSaisieFacture(saisieFacture);
                session.setEtapeCourante("ETAPE_3");
                sessionService.sauvegarderSession(sessionId, session);



                result.put("status", "SUCCESS");
                result.put("message", "Saisie facture validée et sauvegardée");
                result.put("prochaineEtape", "ETAPE_3");
                result.put("saisieFactureEnrichie", saisieFacture);

                log.info("✅ Étape 2 complétée pour session : {} - Facture : {}",
                        sessionId, saisieFacture.getNumeroFacture());
            } else {
                result.put("status", "VALIDATION_ERROR");
                result.put("erreurs", erreurs);
                result.put("message", "Erreurs de validation détectées");

                log.warn("⚠️ Erreurs validation étape 2 pour session {} : {}", sessionId, erreurs);
            }

        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Erreur lors de la validation : " + e.getMessage());

            log.error("❌ Erreur validation étape 2 pour session {} : {}", sessionId, e.getMessage());
        }

        return result;
    }

    /**
     * Génération automatique du numéro de facture
     */
    private String genererNumeroFacture(InformationsGeneralesDTO infos, SaisieFactureDTO saisie) {
        // Format attendu : FA-{MATRICULE}-{ANNEE}-{MOIS}-{PROGRAMME}-{TYPE}-{NUMERO}

        String matricule = infos.getMatriculeApprenant(); // A00003
        String annee = String.valueOf(LocalDate.now().getYear()); // 2025
        String mois = String.format("%02d", LocalDate.now().getMonthValue()); // 08

        // Programme - utiliser celui de la session ou défaut
        String programme = infos.getProgramme() != null ? infos.getProgramme() : "GEN"; // ITQ1, ALC1, etc.

        // Type basé sur natureFacture
        String type = "MENSUALITE".equals(saisie.getNatureFacture()) ? "MEN" : "INS";

        // Numéro séquentiel simple
        String numero = String.valueOf(System.currentTimeMillis() % 100);

        return String.format("FA-%s-%s-%s-%s-%s-%s",
                matricule, annee, mois, programme, type, numero);
        // Résultat : FA-A00003-2025-08-GEN-MEN-45
    }


    /**
     * Récupérer les informations complètes d'un apprenant par matricule
     */
    public Map<String, Object> recupererInfosApprenant(String matricule) {
        Map<String, Object> result = new HashMap<>();

        try {
            log.info("🔍 Recherche apprenant avec matricule : {}", matricule);

            ResponseEntity<ApprenantDTO> response = apprenantClient.findApprenantByMatricule(matricule);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                ApprenantDTO apprenant = response.getBody();

                // Enrichir avec les données de la personne si personneId existe
                PersonneDTO personne = null;
                if (apprenant.getPersonneId() != null) {
                    try {
                        ResponseEntity<PersonneDTO> personneResponse = personneClient.findPersonneById(apprenant.getPersonneId());
                        if (personneResponse.getStatusCode().is2xxSuccessful() && personneResponse.getBody() != null) {
                            personne = personneResponse.getBody();
                        }
                    } catch (Exception e) {
                        log.warn("⚠️ Impossible de récupérer les données personne pour ID {} : {}", apprenant.getPersonneId(), e.getMessage());
                    }
                }

                result.put("status", "SUCCESS");
                result.put("apprenant", apprenant);
                result.put("personne", personne);
                result.put("message", "Apprenant trouvé");

                log.info("✅ Apprenant trouvé : matricule={}, personneId={}",
                        apprenant.getMatricule(), apprenant.getPersonneId());

                if (personne != null) {
                    log.info("✅ Données personne : {} {}", personne.getNom(), personne.getPrenom());
                }

            } else {
                result.put("status", "NOT_FOUND");
                result.put("message", "Apprenant non trouvé avec le matricule : " + matricule);

                log.warn("⚠️ Apprenant non trouvé : {}", matricule);
            }

        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Erreur lors de la recherche : " + e.getMessage());

            log.error("❌ Erreur recherche apprenant {} : {}", matricule, e.getMessage());
        }

        return result;
    }

    /**
     * Récupérer toutes les données académiques (classes, etc.)
     */
    /**
     * Récupérer toutes les données académiques (programmes, niveaux, classes)
     */
    public Map<String, Object> recupererDonneesAcademiques() {
        Map<String, Object> result = new HashMap<>();

        try {
            log.info("Récupération des données académiques complètes");

            // 1. Récupérer tous les programmes
            List<ProgrammeDTO> programmes = new ArrayList<>();
            try {
                ResponseEntity<List<ProgrammeDTO>> programmesResponse = programmeClient.findAllProgrammes();
                if (programmesResponse.getStatusCode().is2xxSuccessful() && programmesResponse.getBody() != null) {
                    programmes = programmesResponse.getBody();
                    log.info("{} programmes récupérés", programmes.size());
                }
            } catch (Exception e) {
                log.error("Erreur récupération programmes : {}", e.getMessage());
                programmes = creerProgrammesParDefaut();
            }

            // 2. Récupérer tous les niveaux
            List<NiveauDTO> niveaux = new ArrayList<>();
            try {
                ResponseEntity<List<NiveauDTO>> niveauxResponse = niveauClient.findAllNiveaux();
                if (niveauxResponse.getStatusCode().is2xxSuccessful() && niveauxResponse.getBody() != null) {
                    niveaux = niveauxResponse.getBody();
                    log.info("{} niveaux récupérés", niveaux.size());
                }
            } catch (Exception e) {
                log.error("Erreur récupération niveaux : {}", e.getMessage());
                niveaux = creerNiveauxParDefaut();
            }

            // 3. Récupérer toutes les classes (votre code existant)
            List<ClasseDTO> classes = new ArrayList<>();
            try {
                ResponseEntity<List<ClasseDTO>> classesResponse = classeClient.findAllClasses();
                if (classesResponse.getStatusCode().is2xxSuccessful() && classesResponse.getBody() != null) {
                    classes = classesResponse.getBody();
                    log.info("{} classes récupérées", classes.size());
                }
            } catch (Exception e) {
                log.error("Erreur récupération classes : {}", e.getMessage());
                classes = new ArrayList<>();
            }

            // Construction de la réponse pour le frontend
            Map<String, Object> data = new HashMap<>();
            data.put("programmes", programmes);
            data.put("niveaux", niveaux);
            data.put("classes", classes);

            result.put("status", "SUCCESS");
            result.put("message", "Données académiques récupérées avec succès");
            result.put("data", data);

            // Métadonnées
            Map<String, Object> meta = new HashMap<>();
            meta.put("totalProgrammes", programmes.size());
            meta.put("totalNiveaux", niveaux.size());
            meta.put("totalClasses", classes.size());
            meta.put("dateGeneration", java.time.Instant.now());
            result.put("meta", meta);

            log.info("Données académiques complètes - Programmes: {}, Niveaux: {}, Classes: {}",
                    programmes.size(), niveaux.size(), classes.size());

        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Erreur lors de la récupération : " + e.getMessage());

            Map<String, Object> emptyData = new HashMap<>();
            emptyData.put("programmes", new ArrayList<>());
            emptyData.put("niveaux", new ArrayList<>());
            emptyData.put("classes", new ArrayList<>());
            result.put("data", emptyData);

            log.error("Erreur globale récupération données académiques : {}", e.getMessage());
        }

        return result;
    }

    // Méthodes de fallback
    private List<ProgrammeDTO> creerProgrammesParDefaut() {
        List<ProgrammeDTO> programmes = new ArrayList<>();

        ProgrammeDTO prog1 = new ProgrammeDTO();
        prog1.setId(1L);
        prog1.setTitre("Apprentissage Langue Arabe");
        prog1.setFraisInscription(BigDecimal.valueOf(15000.0));
        programmes.add(prog1);

        ProgrammeDTO prog2 = new ProgrammeDTO();
        prog2.setId(2L);
        prog2.setTitre("Formation Informatique");
        prog2.setFraisInscription(BigDecimal.valueOf(25000.0));
        programmes.add(prog2);

        return programmes;
    }

    private List<NiveauDTO> creerNiveauxParDefaut() {
        List<NiveauDTO> niveaux = new ArrayList<>();

        NiveauDTO niveau1 = new NiveauDTO();
        niveau1.setId(1L);
        niveau1.setCode("ALC1");
        niveau1.setFraisInscription(BigDecimal.valueOf(15000.0));
        niveau1.setMensualite(BigDecimal.valueOf(12000.0));
        niveau1.setProgrammeId(1L);
        niveaux.add(niveau1);

        NiveauDTO niveau2 = new NiveauDTO();
        niveau2.setId(2L);
        niveau2.setCode("ALC2");
        niveau2.setFraisInscription(BigDecimal.valueOf(15000.0));
        niveau2.setMensualite(BigDecimal.valueOf(12000.0));
        niveau2.setProgrammeId(1L);
        niveaux.add(niveau2);

        return niveaux;
    }

    /**
     * Valider et enrichir automatiquement les informations générales
     */
    public Map<String, Object> validerEtEnrichirInformationsGenerales(String sessionId, InformationsGeneralesDTO informations) {
        Map<String, Object> result = new HashMap<>();
        List<String> erreurs = new ArrayList<>();

        try {
            // Récupérer la session
            FactureCreationSessionDTO session = sessionService.recupererSession(sessionId);
            if (session == null) {
                result.put("status", "ERROR");
                result.put("message", "Session non trouvée");
                return result;
            }

            // Enrichir avec les données apprenant si matricule fourni
            if (informations.getMatriculeApprenant() != null && !informations.getMatriculeApprenant().trim().isEmpty()) {
                Map<String, Object> apprenantInfo = recupererInfosApprenant(informations.getMatriculeApprenant());

                if ("SUCCESS".equals(apprenantInfo.get("status"))) {
                    ApprenantDTO apprenant = (ApprenantDTO) apprenantInfo.get("apprenant");
                    PersonneDTO personne = (PersonneDTO) apprenantInfo.get("personne");

                    // Auto-remplir les champs manquants depuis PersonneDTO
                    if (personne != null) {
                        if (informations.getNomApprenant() == null || informations.getNomApprenant().isEmpty()) {
                            informations.setNomApprenant(personne.getNom());
                        }
                        if (informations.getPrenomApprenant() == null || informations.getPrenomApprenant().isEmpty()) {
                            informations.setPrenomApprenant(personne.getPrenom());
                        }
                        if (informations.getAdresseComplete() == null || informations.getAdresseComplete().isEmpty()) {
                            informations.setAdresseComplete(personne.getAdresse());
                        }
                        if (informations.getTelPrincipal() == null || informations.getTelPrincipal().isEmpty()) {
                            informations.setTelPrincipal(personne.getTelephonePrincipal());
                        }
                        if (informations.getEmail() == null || informations.getEmail().isEmpty()) {
                            informations.setEmail(personne.getEmailPrincipal());
                        }

                        log.info("✅ Informations auto-remplies pour : {} {}",
                                personne.getNom(), personne.getPrenom());
                    }

                } else {
                    erreurs.add("Apprenant introuvable avec le matricule : " + informations.getMatriculeApprenant());
                }
            }

/*            // Validations métier
            if (informations.getMatriculeApprenant() == null || informations.getMatriculeApprenant().trim().isEmpty()) {
                erreurs.add("Le matricule apprenant est obligatoire");
            }
            if (informations.getNatureFacture() == null) {
                erreurs.add("La nature de la facture est obligatoire");
            }*/

            // ✅ NOUVEAU CODE avec String :
// Validations métier
            if (informations.getMatriculeApprenant() == null || informations.getMatriculeApprenant().trim().isEmpty()) {
                erreurs.add("Le matricule apprenant est obligatoire");
            }
            if (informations.getNatureFacture() == null || informations.getNatureFacture().trim().isEmpty()) {
                erreurs.add("La nature de la facture est obligatoire");
            } else {
                // ✅ Validation que la valeur String est valide :
                String[] valeursValides = {"INSCRIPTION", "MENSUALITE", "MANUEL", "AUTRE"};
                boolean valeurValide = false;
                for (String valeur : valeursValides) {
                    if (valeur.equals(informations.getNatureFacture())) {
                        valeurValide = true;
                        break;
                    }
                }
                if (!valeurValide) {
                    erreurs.add("Nature de facture invalide. Valeurs acceptées : INSCRIPTION, MENSUALITE, MANUEL, AUTRE");
                }
            }

            // Sauvegarder si pas d'erreurs
            if (erreurs.isEmpty()) {
                session.setInformationsGenerales(informations);
                session.setEtapeCourante("ETAPE_2");
                sessionService.sauvegarderSession(sessionId, session);

                result.put("status", "SUCCESS");
                result.put("message", "Informations générales validées et sauvegardées");
                result.put("prochaineEtape", "ETAPE_2");
                result.put("informationsEnrichies", informations);

                log.info("✅ Étape 1 complétée avec enrichissement pour session : {}", sessionId);

            } else {
                result.put("status", "VALIDATION_ERROR");
                result.put("erreurs", erreurs);
                result.put("message", "Erreurs de validation détectées");

                log.warn("⚠️ Erreurs validation étape 1 pour session {} : {}", sessionId, erreurs);
            }

        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Erreur lors de la validation : " + e.getMessage());

            log.error("❌ Erreur validation étape 1 pour session {} : {}", sessionId, e.getMessage());
        }

        return result;
    }

    /**
     * Finaliser la création de la facture (Étape 3)
     */
    public Map<String, Object> finaliserCreationFacture(String sessionId) {
        Map<String, Object> result = new HashMap<>();
        List<String> erreurs = new ArrayList<>();

        try {
            // Récupérer la session
            FactureCreationSessionDTO session = sessionService.recupererSession(sessionId);
            if (session == null) {
                result.put("status", "ERROR");
                result.put("message", "Session non trouvée");
                return result;
            }

            // Vérifier qu'on est bien à l'étape 3
            if (!"ETAPE_3".equals(session.getEtapeCourante())) {
                result.put("status", "ERROR");
                result.put("message", "Étape 3 non accessible. Étape courante : " + session.getEtapeCourante());
                return result;
            }

            // Vérifier que toutes les données nécessaires sont présentes
            if (session.getInformationsGenerales() == null) {
                erreurs.add("Les informations générales sont manquantes");
            }
            if (session.getSaisieFacture() == null) {
                erreurs.add("La saisie facture est manquante");
            }

            if (!erreurs.isEmpty()) {
                result.put("status", "VALIDATION_ERROR");
                result.put("erreurs", erreurs);
                result.put("message", "Données incomplètes pour finaliser la facture");
                return result;
            }

            // NOUVEAU : Conversion session → FactureDTO
            FactureDTO factureDTO = sessionMapper.sessionToFactureDTO(session);
            factureDTO.setId(null);

            // NOUVEAU : Sauvegarde en base de données
            FactureDTO factureSauvee = factureService.createFacture(factureDTO);

            // Construire la facture finale pour retour
            Map<String, Object> factureComplete = construireFactureComplete(session);

            // Marquer la session comme terminée
            session.setEtapeCourante("TERMINEE");
            sessionService.sauvegarderSession(sessionId, session);

            result.put("status", "SUCCESS");
            result.put("message", "Facture créée et sauvegardée avec succès");
            result.put("numeroFacture", factureSauvee.getNumero());
            result.put("factureId", factureSauvee.getId()); // ✅ ID en base
            result.put("factureComplete", factureComplete);
            result.put("sessionId", sessionId);
            result.put("dateCreation", session.getDateCreation());

            log.info("✅ Facture finalisée et sauvée en BDD - ID: {}, Numéro: {}, Session: {}",
                    factureSauvee.getId(), factureSauvee.getNumero(), sessionId);

        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Erreur lors de la finalisation : " + e.getMessage());
            log.error("❌ Erreur finalisation session {} : {}", sessionId, e.getMessage(), e);
        }

        return result;
    }


    public Map<String, Object> recupererFactureFinalisee(String sessionId) {
        Map<String, Object> result = new HashMap<>();

        try {
            FactureCreationSessionDTO session = sessionService.recupererSession(sessionId);

            if (session == null || !"TERMINEE".equals(session.getEtapeCourante())) {
                result.put("status", "ERROR");
                result.put("message", "Session non trouvée ou facture non finalisée");
                return result;
            }

            String numeroFacture = session.getSaisieFacture().getNumeroFacture();

            // Rechercher la facture en BDD par numéro
            List<FactureDTO> factures = factureService.searchByNumeroFacture(numeroFacture);

            if (factures.isEmpty()) {
                result.put("status", "ERROR");
                result.put("message", "Facture introuvable en base de données");
                return result;
            }

            FactureDTO facture = factures.get(0);

            result.put("status", "SUCCESS");
            result.put("facture", facture);
            result.put("message", "Facture récupérée depuis la base de données");

            log.info("✅ Facture récupérée - ID: {}, Numéro: {}", facture.getId(), facture.getNumero());

        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Erreur lors de la récupération : " + e.getMessage());
            log.error("❌ Erreur récupération facture pour session {} : {}", sessionId, e.getMessage());
        }

        return result;
    }

    /**
     * Construire la facture complète avec toutes les informations
     */
    private Map<String, Object> construireFactureComplete(FactureCreationSessionDTO session) {
        Map<String, Object> facture = new HashMap<>();

        InformationsGeneralesDTO infosGenerales = session.getInformationsGenerales();
        SaisieFactureDTO saisieFacture = session.getSaisieFacture();

        // Informations de la facture
        facture.put("numeroFacture", saisieFacture.getNumeroFacture());
        facture.put("dateCreation", session.getDateCreation());
        facture.put("datePaiement", saisieFacture.getDatePaiement());
        facture.put("dateEcheance", saisieFacture.getDateEcheance());
        facture.put("natureFacture", saisieFacture.getNatureFacture());

        // Informations apprenant
        Map<String, Object> apprenant = new HashMap<>();
        apprenant.put("matricule", infosGenerales.getMatriculeApprenant());
        apprenant.put("nom", infosGenerales.getNomApprenant());
        apprenant.put("prenom", infosGenerales.getPrenomApprenant());
        apprenant.put("email", infosGenerales.getEmail());
        apprenant.put("telephone", infosGenerales.getTelPrincipal());
        apprenant.put("adresse", infosGenerales.getAdresseComplete());
        facture.put("apprenant", apprenant);

        // Informations académiques
        Map<String, Object> academique = new HashMap<>();
        academique.put("niveau", infosGenerales.getNiveau());
        academique.put("classe", infosGenerales.getClasse());
        academique.put("programme", infosGenerales.getProgramme());
        facture.put("academique", academique);

        // Détails financiers
        Map<String, Object> financier = new HashMap<>();
        financier.put("motifPaiement", saisieFacture.getMotifPaiement());
        financier.put("periodeConcernee", saisieFacture.getPeriodeConcernee());
        financier.put("description", saisieFacture.getDescription());
        financier.put("quantite", saisieFacture.getQuantite());
        financier.put("prixUnitaire", saisieFacture.getPrixUnitaire());
        financier.put("total", saisieFacture.getTotal());
        financier.put("reliquat", saisieFacture.getReliquat());
        financier.put("modePaiement", saisieFacture.getModePaiement());
        facture.put("financier", financier);

        // Métadonnées
        facture.put("statut", "FINALISEE");
        facture.put("sessionId", session.getSessionId());

        return facture;
    }



}
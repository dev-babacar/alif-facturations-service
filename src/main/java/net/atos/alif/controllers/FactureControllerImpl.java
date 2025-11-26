package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.FactureController;
import net.atos.alif.dto.FactureDTO;

import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;
import net.atos.alif.services.FactureService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

import java.text.ParseException;
import java.util.List;


@Slf4j
@AllArgsConstructor
@RestController
public class FactureControllerImpl implements FactureController {

    private final FactureService factureService;

    @Override
    public ResponseEntity<FactureDTO> createFacture(FactureDTO factureDTO) throws Exception {
        log.debug("REST request to create a FactureDTO object : {} ", factureDTO);
        FactureDTO aFactureDTO = factureService.createFacture(factureDTO);
        return new ResponseEntity<>(aFactureDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<FactureDTO> updateFacture(FactureDTO factureDTO) throws Exception {
        log.debug("REST request to update the FactureDTO object : {} ", factureDTO);
        FactureDTO aFactureDTO = factureService.updateFacture(factureDTO);
        return new ResponseEntity<>(aFactureDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FactureDTO>> findAllFactures() {
        log.debug("findFactureDTO Alls() - REST request to get ALL FactureDTOs ");
        List<FactureDTO> aFactureDTOS = factureService.findAllFactures();
        return new ResponseEntity<>(aFactureDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<FactureDTO> findFactureById(Long id) {
        log.debug("findFactureDTOById() - REST request to get FactureDTO with id: {}", id);
        FactureDTO aFactureDTO = factureService.findFactureById(id);
        return new ResponseEntity<>(aFactureDTO, HttpStatus.OK);
    }

    @Override
    public void deleteFacture(Long id) {
        log.debug("deleteFactureDTO() - REST request to delete FactureDTO with id: {}", id);
        factureService.deleteFacture(id);
    }

    // Start user code
    @Override
    public ResponseEntity<Page<FactureDTO>> findAllMontantTotalPercuOperationFacture(Pageable pageable) {
        log.debug("findFactureDTOById() - REST request to get FactureDTO with id: {}");
        Page<FactureDTO> aFactureDTO = factureService.findAllMontantTotalPercuOperationFacture(pageable);
        return new ResponseEntity<>(aFactureDTO, HttpStatus.OK);
    }

    @Override
    public void archiveFacture(Long id) {
        log.debug("archiveFacture() - REST request to archive FactureDTO with id: {}", id);
        factureService.archiveFacture(id);
    }

    /*
     * @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd")
     * 
     * @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd")
     */
    @Override
    public ResponseEntity<Page<FactureDTO>> filterByDate(
            @RequestParam(required = false) String dateEmission,
            @RequestParam(required = false) String dateEcheance,
            Pageable pageable) {

        Page<FactureDTO> result = factureService.filterByDate(dateEmission, dateEcheance, pageable);
        return new ResponseEntity<>(result, HttpStatus.OK);

        // (Date dateEmission, Date dateEcheance)
    }



    // ON privilégie cette api pour la recherche standard
    @Override
    public ResponseEntity<Page<FactureDTO>> standardSearch(String keyWord, Pageable pageable) {
        Page<FactureDTO> result = factureService.advancedSearch1(keyWord, pageable);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FactureDTO>> searchBycriteria(String matricule) {
        List<FactureDTO> aFactureDTO = factureService.searchBycriteria(matricule);
        if (aFactureDTO == null) {
            log.error("Date de naissance invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(aFactureDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FactureDTO>> SearchByBirthday(@PathVariable String dateNaissance) {
        List<FactureDTO> result = factureService.searchByDateNaissance(dateNaissance);
        if (result == null) {
            // log.error("Date de naissance invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FactureDTO>> SearchByName(String nom) {
        List<FactureDTO> result = factureService.searchByNom(nom);
        if (result == null) {
            log.error("nom invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FactureDTO>> SearchByFirstName(String prenom) {
        List<FactureDTO> result = factureService.searchByPrenom(prenom);
        if (result == null) {
            log.error("prenom invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<FactureDTO>> filterFactureByStatutPaiement(@RequestParam StatutPaiement statutPaiement,Pageable pageable) {
        Page<FactureDTO> result = factureService.searchByStatutPaiement(statutPaiement,pageable);
        if (result == null) {
            log.error("statut invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<FactureDTO>> filterFactureByStatutPaiements(List<String> statutsPaiement, Pageable pageable) {
        Page<FactureDTO> result = factureService.findByStatutsPaiement(statutsPaiement,pageable);
        if (result == null) {
            log.error("Pas de facture");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<FactureDTO>> filterFactureByStatutFactures(List<String> statutsFacture, Pageable pageable) {
        Page<FactureDTO> result = factureService.findByStatutsFacture(statutsFacture,pageable);
        if (result == null) {
            log.error("Pas de facture");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FactureDTO>> filterByStatutFacture(@RequestParam StatutFacture statutFacture) {
        List<FactureDTO> result = factureService.filterByStatutFacture(statutFacture);
        if (result == null) {
            log.error("statut invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<FactureDTO>> filterByReliquat(@RequestParam(required = false) BigDecimal minReliquat,
                                                             @RequestParam(required = false) BigDecimal maxReliquat,
                                                             Pageable pageable) {
        Page<FactureDTO> result = factureService.filterBetweenReliquat(minReliquat,maxReliquat,pageable);
        if (result == null) {
            log.error("Pas de facture");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    /*@Override
    public ResponseEntity<List<FactureDTO>> filterByReliquats(@RequestParam(required = false) BigDecimal minReliquat,
                                                             @RequestParam(required = false) BigDecimal maxReliquat) {
        List<FactureDTO> result = factureService.filterBetweenReliquats(minReliquat, maxReliquat);
        if (result == null) {
            log.error("not found");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }*/

    @Override
    public ResponseEntity<List<FactureDTO>> findFactureByNumero(String numero) {
        List<FactureDTO> result = factureService.searchByNumeroFacture(numero);
        if (result == null) {
            log.error("not found");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override

    public ResponseEntity<Page<FactureDTO>> advancedFilter( @RequestParam(required = false) List<String> statutPaiement,
                                                            @RequestParam(required = false) List<String> statutFacture,
                                                            @RequestParam(required = false) String dateEmissionMin,
                                                            @RequestParam(required = false) String dateEmissionMax,
                                                            @RequestParam(required = false) String dateEcheanceMin,
                                                            @RequestParam(required = false) String dateEcheanceMax,
                                                            @RequestParam(required = false) BigDecimal minReliquat,
                                                            @RequestParam(required = false) BigDecimal maxReliquat
                                                            , Pageable pageable) throws ParseException {

            Page<FactureDTO> result = factureService.advancedFilter( statutPaiement,statutFacture, dateEmissionMin, dateEmissionMax,dateEcheanceMin,dateEcheanceMax, minReliquat,
                    maxReliquat, pageable);
            if (result == null) {
                log.error("Pas de facture");
                return null;
            }
            return new ResponseEntity<>(result, HttpStatus.OK);

    }

    @Override
    public ResponseEntity<Page<FactureDTO>> filterBetweenDateEmission(@RequestParam(required = false) String dateEmissionMin, @RequestParam(required = false) String dateEmissionMax, Pageable pageable) throws ParseException {

        Page<FactureDTO> result = factureService.searchBetweenDateEmission(dateEmissionMin,dateEmissionMax,pageable);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<FactureDTO>> filterBetweenDateEcheance(@RequestParam(required = false) String dateEcheanceMin, @RequestParam(required = false) String dateEcheanceMax, Pageable pageable) throws ParseException {
        Page<FactureDTO> result = factureService.searchBetweenDateEcheance(dateEcheanceMin,dateEcheanceMax,pageable);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }


    @Override
    public ResponseEntity<Page<FactureDTO>> advancedSearch(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String matricule,
            @RequestParam(required = false) String numero,
            @RequestParam(required = false) StatutPaiement statutPaiement,
            @RequestParam(required = false) String dateNaissance,
            @RequestParam(required = false) StatutFacture statutFacture, Pageable pageable) {
        Page<FactureDTO> result = factureService.advancedSearchWithCriteres(nom, prenom, matricule, numero,
                statutPaiement, dateNaissance, statutFacture, pageable); //
        if (result == null) {
            log.error("Pas de facture pour cette recherche");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

   /* @Override
    public ResponseEntity<Page<FactureDTO>> advancedSearch1(@RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String numero,
            @RequestParam(required = false) BigDecimal reliquat,
            @RequestParam(required = false) String dateEmission,
            @RequestParam(required = false) String dateNaissance,
            @RequestParam(required = false) String dateEcheance,
            Pageable pageable) {
        Page<FactureDTO> result = factureService.advancedSearchWithCriteres1(nom, prenom, reliquat, numero,
                dateEmission, dateNaissance, dateEcheance, pageable); //

        if (result == null) {
            log.error("Pas de facture pour cette recherche");
            return null;
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }*/
    /**
     * méthode qui calcule le nombre de facture par statutpaiement dans la BDD
     * contrat service
     * */

    @Override
    public ResponseEntity<Long> countFact() {
        Long result = factureService.countFact();
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Long> countFactPerStatutPayment(String statutPaiement) {
        Long result = factureService.countFactPerStatutPayment(statutPaiement);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
/**
 * méthode qui calcule le nombre de facture par statutpaiement dans la BDD
 * contrat service
 * */

    //Count Reliquat
    @Override
    public ResponseEntity<Long> countFactureReliquats() {
        Long count = factureService.getTotalReliquat();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Long> countFactureRemise() {
        Long count = factureService.contFactureRemise();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Long> countFactureByDateSupression() {
        Long count = factureService.countFactByDateSupression();
        return new ResponseEntity<>(count,HttpStatus.OK);
    }
    // End user code

}

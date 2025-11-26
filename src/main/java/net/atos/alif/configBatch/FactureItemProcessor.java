package net.atos.alif.configBatch;

import net.atos.alif.clients.ApprenantFeignClient;
import net.atos.alif.clients.dto.ApprenantDTO;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.entities.FactureEntity;
import net.atos.alif.enums.ModeGeneration;
import net.atos.alif.enums.NatureFacture;
import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;
import net.atos.alif.repository.FactureRepository;
import net.atos.alif.services.impl.FactureServiceImpl;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class FactureItemProcessor implements ItemProcessor<FactureEntity, FactureEntity> {

    FactureServiceImpl factureService;

    @Override
    public FactureEntity process(FactureEntity facture) {
        Date dateActuelle = new Date();
        if (facture.getDateEcheance().before(dateActuelle)) {
            facture.setStatutFacture(StatutFacture.ECHUE);
        } else {
            facture.setStatutFacture(StatutFacture.NON_ECHUE);
        }
        return facture;
    }
    /* @Autowired
    private ApprenantFeignClient apprenantFeignClient;
     public void createFactureForApprenants(FactureEntity facture) {
        List<ApprenantDTO> apprenantDTO = null;
        if (apprenantFeignClient != null) {
            apprenantDTO = apprenantFeignClient.findAllApprenants().getBody();
            for (ApprenantDTO apprenant : apprenantDTO) {
                if (apprenant.getPersonneId() != null && facture.getApprenantId() != apprenant.getPersonneId()) {
                    List<FactureDTO> factureEntities = new ArrayList<>();
                    LocalDate dateEcheance = LocalDate.now().plus(1, ChronoUnit.MONTHS);
                    Date dateEcheanceDate = Date.from(dateEcheance.atStartOfDay(ZoneId.systemDefault()).toInstant());
                    FactureDTO nouvelleFacture = new FactureDTO();
                    nouvelleFacture.setDateEcheance(dateEcheanceDate);
                    nouvelleFacture.setDateEmission(new Date());
                    nouvelleFacture.setApprenant(apprenant);
                    nouvelleFacture.setStatutPaiement(StatutPaiement.NON_PAYE);
                    nouvelleFacture.setNatureFacture(NatureFacture.INSCRIPTION);
                    nouvelleFacture.setModeGeneration(ModeGeneration.MANUEL);
                    nouvelleFacture.setNumero("FA-A00036-2024-10-MEMO1-INS-01");
                    nouvelleFacture.setMontant(BigDecimal.valueOf(25000));
                    Date dateActuelle = new Date();
                    if (nouvelleFacture.getDateEcheance().before(dateActuelle)) {
                        nouvelleFacture.setStatutFacture(StatutFacture.ECHUE);
                    } else {
                        nouvelleFacture.setStatutFacture(StatutFacture.NON_ECHUE);
                    }
                    factureEntities.add(nouvelleFacture);
                    // Associer la facture à l'apprenant
                    apprenant.setFactureList(factureEntities);
                    try {
                        factureService.createFacture(nouvelleFacture);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }*/

}
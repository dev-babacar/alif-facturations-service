package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.OperationFactureController;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.dto.OperationFactureDTO;
import net.atos.alif.services.OperationFactureService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

@Slf4j
@AllArgsConstructor
@RestController
public class OperationFactureControllerImpl implements OperationFactureController {

    private final OperationFactureService operationFactureService;

    @Override
    public ResponseEntity<OperationFactureDTO> createOperationFacture(OperationFactureDTO operationFactureDTO) throws Exception {
        log.debug("REST request to create a OperationFactureDTO object : {} ", operationFactureDTO);
        OperationFactureDTO aOperationFactureDTO = operationFactureService.createOperationFacture(operationFactureDTO);
        return new ResponseEntity<>(aOperationFactureDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<OperationFactureDTO> updateOperationFacture(OperationFactureDTO operationFactureDTO) throws Exception {
        log.debug("REST request to update the OperationFactureDTO object : {} ", operationFactureDTO);
        OperationFactureDTO aOperationFactureDTO = operationFactureService.updateOperationFacture(operationFactureDTO);
        return new ResponseEntity<>(aOperationFactureDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<OperationFactureDTO>> findAllOperationFactures() {
        log.debug("findOperationFactureDTOAlls() - REST request to get ALL OperationFactureDTOs ");
        List<OperationFactureDTO> aOperationFactureDTOS = operationFactureService.findAllOperationFactures();
        return new ResponseEntity<>(aOperationFactureDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<OperationFactureDTO> findOperationFactureById(Long id) {
        log.debug("findOperationFactureDTOById() - REST request to get OperationFactureDTO with id: {}", id);
        OperationFactureDTO aOperationFactureDTO = operationFactureService.findOperationFactureById(id);
        return new ResponseEntity<>(aOperationFactureDTO, HttpStatus.OK);
    }



    @Override
    public void deleteOperationFacture(Long id) {
        log.debug("deleteOperationFactureDTO() - REST request to delete OperationFactureDTO with id: {}", id);
        operationFactureService.deleteOperationFacture(id);
    }
    // Start user code

    @Override
    public ResponseEntity<List<OperationFactureDTO>> createOperationFactureGrouped(List<OperationFactureDTO> operationFactureDTOList) throws Exception {
        log.debug("REST request to create a List of OperationFactureDTO object : {} ", operationFactureDTOList);
        List<OperationFactureDTO> operationFactureDTOS = operationFactureService.createOperationFactureGrouped(operationFactureDTOList);
        return new ResponseEntity<>(operationFactureDTOS, HttpStatus.CREATED);
    }
    // End user code


    // Start user code
    @Override
    public ResponseEntity<List<OperationFactureDTO>> filterByReliquat(BigDecimal minReliquat, BigDecimal maxReliquat) {
        List<OperationFactureDTO> aOperationFactureDTOS = operationFactureService.filterOperationsByReliquat(minReliquat,maxReliquat);
        return  new ResponseEntity<>(aOperationFactureDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<Map<String, Object>>> getAdditionalData(Pageable pageable) {
        Page<Map<String, Object>> additionalData = operationFactureService.getAdditionalData(pageable);
        return ResponseEntity.ok(additionalData);

    }

    @Override
    public ResponseEntity<List<Map<String, Object>>> filterFactureByModePaiements(List<String> modePaiement) {
        List<Map<String, Object>> aOperationFactureDTOS = operationFactureService.findByModePaiements(modePaiement);
        return  new ResponseEntity<>(aOperationFactureDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Page<Map<String, Object>>> advancedFilter(@RequestParam(required = false) List<String> modePaiement,
                                                                    @RequestParam(required = false) List<String> natureOperation,
                                                                    @RequestParam(required = false)  String dateOpMin,
                                                                    @RequestParam(required = false)   String dateOpMax,
                                                                    @RequestParam(required = false)   BigDecimal minReliquat,
                                                                    @RequestParam(required = false)  BigDecimal maxReliquat,
                                                                    Pageable pageable) throws ParseException {
        Page<Map<String, Object>> aOperationFactureDTOS = operationFactureService.advancedFilter(modePaiement,natureOperation,dateOpMin,dateOpMax,minReliquat,maxReliquat,pageable);
        return  new ResponseEntity<>(aOperationFactureDTOS, HttpStatus.OK);
    }
    // End user code
}

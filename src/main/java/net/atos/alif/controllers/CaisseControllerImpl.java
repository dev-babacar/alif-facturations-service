package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.CaisseController;
import net.atos.alif.dto.CaisseDTO;
import net.atos.alif.services.CaisseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class CaisseControllerImpl implements CaisseController {

    private final CaisseService caisseService;

    @Override
    public ResponseEntity<CaisseDTO> createCaisse(CaisseDTO caisseDTO) throws Exception {
        log.debug("REST request to create a CaisseDTO object : {} ", caisseDTO);
        CaisseDTO aCaisseDTO = caisseService.createCaisse(caisseDTO);
        return new ResponseEntity<>(aCaisseDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CaisseDTO> updateCaisse(CaisseDTO caisseDTO) throws Exception {
        log.debug("REST request to update the CaisseDTO object : {} ", caisseDTO);
        CaisseDTO aCaisseDTO = caisseService.updateCaisse(caisseDTO);
        return new ResponseEntity<>(aCaisseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<CaisseDTO>> findAllCaisses() {
        log.debug("findCaisseDTOAlls() - REST request to get ALL CaisseDTOs ");
        List<CaisseDTO> aCaisseDTOS = caisseService.findAllCaisses();
        return new ResponseEntity<>(aCaisseDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CaisseDTO> findCaisseById(Long id) {
        log.debug("findCaisseDTOById() - REST request to get CaisseDTO with id: {}", id);
        CaisseDTO aCaisseDTO = caisseService.findCaisseById(id);
        return new ResponseEntity<>(aCaisseDTO, HttpStatus.OK);
    }

    @Override
    public void deleteCaisse(Long id) {
        log.debug("deleteCaisseDTO() - REST request to delete CaisseDTO with id: {}", id);
        caisseService.deleteCaisse(id);
    }
	
	// Start user code
	
	// End user code
}

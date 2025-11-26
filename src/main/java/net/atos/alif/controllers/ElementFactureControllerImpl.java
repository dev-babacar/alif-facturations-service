package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ElementFactureController;
import net.atos.alif.dto.ElementFactureDTO;
import net.atos.alif.services.ElementFactureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ElementFactureControllerImpl implements ElementFactureController {

    private final ElementFactureService elementFactureService;

    @Override
    public ResponseEntity<ElementFactureDTO> createElementFacture(ElementFactureDTO elementFactureDTO) throws Exception {
        log.debug("REST request to create a ElementFactureDTO object : {} ", elementFactureDTO);
        ElementFactureDTO aElementFactureDTO = elementFactureService.createElementFacture(elementFactureDTO);
        return new ResponseEntity<>(aElementFactureDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ElementFactureDTO> updateElementFacture(ElementFactureDTO elementFactureDTO) throws Exception {
        log.debug("REST request to update the ElementFactureDTO object : {} ", elementFactureDTO);
        ElementFactureDTO aElementFactureDTO = elementFactureService.updateElementFacture(elementFactureDTO);
        return new ResponseEntity<>(aElementFactureDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ElementFactureDTO>> findAllElementFactures() {
        log.debug("findElementFactureDTOAlls() - REST request to get ALL ElementFactureDTOs ");
        List<ElementFactureDTO> aElementFactureDTOS = elementFactureService.findAllElementFactures();
        return new ResponseEntity<>(aElementFactureDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ElementFactureDTO> findElementFactureById(Long id) {
        log.debug("findElementFactureDTOById() - REST request to get ElementFactureDTO with id: {}", id);
        ElementFactureDTO aElementFactureDTO = elementFactureService.findElementFactureById(id);
        return new ResponseEntity<>(aElementFactureDTO, HttpStatus.OK);
    }

    @Override
    public void deleteElementFacture(Long id) {
        log.debug("deleteElementFactureDTO() - REST request to delete ElementFactureDTO with id: {}", id);
        elementFactureService.deleteElementFacture(id);
    }
}

package net.atos.alif.clients;

import net.atos.alif.clients.dto.ProgrammeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface ProgrammeFeignClient {

    String API_ROOT = "/api/v1/classes/programme";

    /**
     * Find All Programme
     * @generated
     */
    @GetMapping(API_ROOT)
    ResponseEntity<List<ProgrammeDTO>> findAllProgrammes();;

    /**
     * Find Programme by Id
     * @generated
     */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<ProgrammeDTO> findProgrammeById(@PathVariable("id") Long id);
}

package net.atos.alif.clients;

import net.atos.alif.clients.dto.NiveauDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface NiveauFeignClient {

    String API_ROOT = "/api/v1/classes/niveau";

    @GetMapping(value = API_ROOT)
    ResponseEntity<List<NiveauDTO>> findAllNiveaux();

    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<NiveauDTO> findNiveauById(@PathVariable("id") Long id);

    // Méthode pour filtrer les niveaux par programme
    @GetMapping(API_ROOT + "/programme/{programmeId}")
    List<NiveauDTO> findNiveauxByProgrammeId(@PathVariable("programmeId") Long programmeId);
}

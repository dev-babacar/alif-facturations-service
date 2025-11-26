package net.atos.alif.clients;

import net.atos.alif.clients.dto.MensualiteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

/**
 * Interface MensualiteFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface MensualiteFeignClient {

    String API_ROOT = "/api/v1/classes/Mensualite";
	
	/**
	 * Create Mensualite
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<MensualiteDTO> createMensualite(@RequestBody MensualiteDTO mensualiteDTO);
	
	/**
	 * Update Mensualite
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<MensualiteDTO> updateMensualite(@RequestBody MensualiteDTO mensualiteDTO);
	
	/**
	 * Delete Mensualite
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteMensualite(@PathVariable Long id);

	/**
	 * Find Mensualite by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<MensualiteDTO> findMensualiteById(@PathVariable Long id);
	
	/**
	 * Find All Mensualite
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<MensualiteDTO>> findAllMensualites();
}

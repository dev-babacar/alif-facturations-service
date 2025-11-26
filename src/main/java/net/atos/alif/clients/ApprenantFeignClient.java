package net.atos.alif.clients;

import net.atos.alif.clients.dto.ApprenantDTO;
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
 * Interface ApprenantFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface ApprenantFeignClient {

    String API_ROOT = "/api/v1/apprenants/apprenant";

	/**
	 * Create Apprenant
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<ApprenantDTO> createApprenant(@RequestBody ApprenantDTO apprenantDTO);
	
	/**
	 * Update Apprenant
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<ApprenantDTO> updateApprenant(@RequestBody ApprenantDTO apprenantDTO);
	
	/**
	 * Delete Apprenant
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteApprenant(@PathVariable Long id);

	/**
	 * Find Apprenant by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<ApprenantDTO> findApprenantById(@PathVariable Long id);
	
	/**
	 * Find All Apprenant
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<ApprenantDTO>> findAllApprenants();

	// Start user code
	/**
	 * Find Apprenant by Id
	 * @generated
	 */
	@GetMapping(API_ROOT + "/matricule/{matricule}")
	ResponseEntity<ApprenantDTO> findApprenantByMatricule(@PathVariable String matricule);
   // End user code
}

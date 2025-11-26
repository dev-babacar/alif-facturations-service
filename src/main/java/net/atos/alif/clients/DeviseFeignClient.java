package net.atos.alif.clients;

import net.atos.alif.clients.dto.DeviseDTO;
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
 * Interface DeviseFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface DeviseFeignClient {

    String API_ROOT = "/api/v1/classes/devise";
	
	/**
	 * Create Devise
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<DeviseDTO> createDevise(@RequestBody DeviseDTO deviseDTO);
	
	/**
	 * Update Devise
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<DeviseDTO> updateDevise(@RequestBody DeviseDTO deviseDTO);
	
	/**
	 * Delete Devise
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteDevise(@PathVariable Long id);

	/**
	 * Find Devise by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<DeviseDTO> findDeviseById(@PathVariable Long id);
	
	/**
	 * Find All Devise
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<DeviseDTO>> findAllDevises();
}

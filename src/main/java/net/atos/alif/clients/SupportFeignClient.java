package net.atos.alif.clients;

import net.atos.alif.clients.dto.SupportDTO;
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
 * Interface SupportFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface SupportFeignClient {

    String API_ROOT = "/api/v1/classes/Support";
	
	/**
	 * Create Support
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<SupportDTO> createSupport(@RequestBody SupportDTO supportDTO);
	
	/**
	 * Update Support
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<SupportDTO> updateSupport(@RequestBody SupportDTO supportDTO);
	
	/**
	 * Delete Support
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteSupport(@PathVariable Long id);

	/**
	 * Find Support by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<SupportDTO> findSupportById(@PathVariable Long id);
	
	/**
	 * Find All Support
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<SupportDTO>> findAllSupports();
}

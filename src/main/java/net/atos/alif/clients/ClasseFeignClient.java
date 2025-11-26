package net.atos.alif.clients;

import net.atos.alif.clients.dto.ClasseDTO;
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
 * Interface ClasseFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface ClasseFeignClient {

    String API_ROOT = "/api/v1/classes/classe";
	
	/**
	 * Create Classe
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<ClasseDTO> createClasse(@RequestBody ClasseDTO classeDTO);
	
	/**
	 * Update Classe
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<ClasseDTO> updateClasse(@RequestBody ClasseDTO classeDTO);
	
	/**
	 * Delete Classe
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteClasse(@PathVariable Long id);

	/**
	 * Find Classe by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<ClasseDTO> findClasseById(@PathVariable Long id);


	/**
	 * Find All Classe
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<ClasseDTO>> findAllClasses();
}

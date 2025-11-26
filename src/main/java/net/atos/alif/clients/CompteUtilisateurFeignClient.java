package net.atos.alif.clients;

import net.atos.alif.clients.dto.CompteUtilisateurDTO;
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
 * Interface CompteUtilisateurFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface CompteUtilisateurFeignClient {

    String API_ROOT = "/api/v1/classes/compteUtilisateur";
	
	/**
	 * Create CompteUtilisateur
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<CompteUtilisateurDTO> createCompteUtilisateur(@RequestBody CompteUtilisateurDTO compteUtilisateurDTO);
	
	/**
	 * Update CompteUtilisateur
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<CompteUtilisateurDTO> updateCompteUtilisateur(@RequestBody CompteUtilisateurDTO compteUtilisateurDTO);
	
	/**
	 * Delete CompteUtilisateur
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteCompteUtilisateur(@PathVariable Long id);

	/**
	 * Find CompteUtilisateur by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<CompteUtilisateurDTO> findCompteUtilisateurById(@PathVariable Long id);
	
	/**
	 * Find All CompteUtilisateur
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<CompteUtilisateurDTO>> findAllCompteUtilisateurs();
}

package net.atos.alif.clients;

import net.atos.alif.clients.dto.PersonneDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * Interface PersonneFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface PersonneFeignClient {

    String API_ROOT = "/api/v1/classes/personne";
	
	/**
	 * Create Personne
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<PersonneDTO> createPersonne(@RequestBody PersonneDTO personneDTO);
	
	/**
	 * Update Personne
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<PersonneDTO> updatePersonne(@RequestBody PersonneDTO personneDTO);
	
	/**
	 * Delete Personne
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deletePersonne(@PathVariable Long id);

	/**
	 * Find Personne by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<PersonneDTO> findPersonneById(@PathVariable Long id);
	
	/**
	 * Find All Personne
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<PersonneDTO>> findAllPersonnes();

	// Start user code
	/**
	 * Find All Personne by name and prenom
	 * @generated
	 */
	@GetMapping(API_ROOT+ "/search/{nom}/{prenom}")
	ResponseEntity<List<PersonneDTO>> findPersonneByNomPrenom(@PathVariable(name = "nom", required = false)  String nom, @PathVariable(name = "prenom", required = false)  String prenom);

	/**
	 * Find All Personne by dateNaissance
	 * @generated
	 */
	@GetMapping(API_ROOT + "/date_naissance/{dateNaissance}")
	ResponseEntity<List<PersonneDTO>> findPersonneByDateNaissance(@PathVariable String dateNaissance);

	@GetMapping(API_ROOT + "/name_search/{nom}")
	ResponseEntity<List<PersonneDTO>> findPersonneByNom(@PathVariable String nom);

	@GetMapping(API_ROOT + "/firstname_search/{prenom}")
	ResponseEntity<List<PersonneDTO>> findPersonneByPrenom(@PathVariable String prenom);
	// end user code

}

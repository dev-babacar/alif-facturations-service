package net.atos.alif.services;

import net.atos.alif.dto.CaisseDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link CaisseDTO} objects.
 */
public interface CaisseService {

    /**
     * Save a {@link CaisseDTO} object
     * @param caisseDTO The DTO object
     * @return  The stored {@link CaisseDTO} object
	 */
    CaisseDTO createCaisse(CaisseDTO caisseDTO) throws Exception;

    /**
     * Find By id a {@link CaisseDTO} object by its id
     * @param id The id of the {@link CaisseDTO} object
     * @return The found {@link CaisseDTO} object
     */
    CaisseDTO findCaisseById(Long id);

    /**
     * Find all {@link CaisseDTO} objects
     * @return The list of {@link CaisseDTO} objects
     */
    List<CaisseDTO> findAllCaisses();

    /**
     * Update a {@link CaisseDTO} object
     * @param caisseDTO The {@link CaisseDTO} object
     * @return The updated {@link CaisseDTO} object
     */
    CaisseDTO updateCaisse(CaisseDTO caisseDTO) throws Exception;

    /**
     * Delete a {@link CaisseDTO} object
     * @param id The id of the {@link CaisseDTO} object
     */
    void deleteCaisse(Long id);

    /**
     * Check if a {@link CaisseDTO} object exists
     * @param id The id of the {@link CaisseDTO} object
     * @return True if the {@link CaisseDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link CaisseDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link CaisseDTO} object
	 * @param caisseDTO The DTO object
	 */
	void checkFields(CaisseDTO caisseDTO) throws Exception;
	
	// Start user code
	
	// End user code
}

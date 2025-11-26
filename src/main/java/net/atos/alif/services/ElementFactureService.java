package net.atos.alif.services;

import net.atos.alif.dto.ElementFactureDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ElementFactureDTO} objects.
 */
public interface ElementFactureService {

    /**
     * Save a {@link ElementFactureDTO} object
     * @param elementFactureDTO The DTO object
     * @return  The stored {@link ElementFactureDTO} object
	 */
    ElementFactureDTO createElementFacture(ElementFactureDTO elementFactureDTO) throws Exception;

    /**
     * Find By id a {@link ElementFactureDTO} object by its id
     * @param id The id of the {@link ElementFactureDTO} object
     * @return The found {@link ElementFactureDTO} object
     */
    ElementFactureDTO findElementFactureById(Long id);

    /**
     * Find all {@link ElementFactureDTO} objects
     * @return The list of {@link ElementFactureDTO} objects
     */
    List<ElementFactureDTO> findAllElementFactures();

    /**
     * Update a {@link ElementFactureDTO} object
     * @param elementFactureDTO The {@link ElementFactureDTO} object
     * @return The updated {@link ElementFactureDTO} object
     */
    ElementFactureDTO updateElementFacture(ElementFactureDTO elementFactureDTO) throws Exception;

    /**
     * Delete a {@link ElementFactureDTO} object
     * @param id The id of the {@link ElementFactureDTO} object
     */
    void deleteElementFacture(Long id);

    /**
     * Check if a {@link ElementFactureDTO} object exists
     * @param id The id of the {@link ElementFactureDTO} object
     * @return True if the {@link ElementFactureDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ElementFactureDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ElementFactureDTO} object
	 * @param elementFactureDTO The DTO object
	 */
	void checkFields(ElementFactureDTO elementFactureDTO) throws Exception;
}

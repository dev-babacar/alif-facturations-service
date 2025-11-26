package net.atos.alif.services;

import net.atos.alif.dto.FactureDTO;
import net.atos.alif.dto.OperationFactureDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;
import java.lang.Exception;
import java.util.Map;

/**
 * Service for managing {@link OperationFactureDTO} objects.
 */
public interface OperationFactureService {

    /**
     * Save a {@link OperationFactureDTO} object
     * @param operationFactureDTO The DTO object
     * @return  The stored {@link OperationFactureDTO} object
	 */
    OperationFactureDTO createOperationFacture(OperationFactureDTO operationFactureDTO) throws Exception;

    /**
     * Find By id a {@link OperationFactureDTO} object by its id
     * @param id The id of the {@link OperationFactureDTO} object
     * @return The found {@link OperationFactureDTO} object
     */
    OperationFactureDTO findOperationFactureById(Long id);

    /**
     * Find all {@link OperationFactureDTO} objects
     * @return The list of {@link OperationFactureDTO} objects
     */
    List<OperationFactureDTO> findAllOperationFactures();

    /**
     * Update a {@link OperationFactureDTO} object
     * @param operationFactureDTO The {@link OperationFactureDTO} object
     * @return The updated {@link OperationFactureDTO} object
     */
    OperationFactureDTO updateOperationFacture(OperationFactureDTO operationFactureDTO) throws Exception;

    /**
     * Delete a {@link OperationFactureDTO} object
     * @param id The id of the {@link OperationFactureDTO} object
     */
    void deleteOperationFacture(Long id);

    /**
     * Check if a {@link OperationFactureDTO} object exists
     * @param id The id of the {@link OperationFactureDTO} object
     * @return True if the {@link OperationFactureDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link OperationFactureDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link OperationFactureDTO} object
	 * @param operationFactureDTO The DTO object
	 */
	void checkFields(OperationFactureDTO operationFactureDTO) throws Exception;
    // Start user code

    List<OperationFactureDTO> createOperationFactureGrouped(List<OperationFactureDTO> operationFactureDTOList) throws Exception;
    Page<OperationFactureDTO> findAllOperationFacture(Pageable pageable);
     Page<Map<String, Object>> getAdditionalData(Pageable pageable);
     List<Map<String, Object>> findByModePaiements(List<String> modePaiements);
     List<Map<String, Object>> findByNatureOperations(List<String> natureOperations);
    List<Map<String, Object>> searchBetweenDateOperation(String dateOpMin,String dateOpMax) throws ParseException;
    List<Map<String, Object>> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat);
    Page<Map<String, Object>> advancedFilter(List<String> modePaiements, List<String> natureOperations, String dateOpMin, String dateOpMax, BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) throws ParseException;
    // End user code
    // Start user code
    public List<OperationFactureDTO> filterOperationsByReliquat(BigDecimal minReliquat, BigDecimal maxReliquat);
    // End user code


}

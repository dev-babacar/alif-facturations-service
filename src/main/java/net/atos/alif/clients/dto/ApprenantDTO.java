package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import net.atos.alif.clients.enums.StatutApprenant;
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.clients.dto.CandidatDTO;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.dto.FactureDTO;

/**
 * A ApprenantDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ApprenantDTO extends CandidatDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private String matricule;

	private StatutApprenant statut;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<FactureDTO> factureList = new ArrayList<>();

	// Start user code
	private Long personneId;
	// end user code
	// GLOBAL_GETTERS_SETTERS

		
}

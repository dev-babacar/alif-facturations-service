package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.clients.enums.NiveauEcrit;
import net.atos.alif.clients.enums.NiveauOral;
import java.util.Date;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

/**
 * A LangueCandidatDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class LangueCandidatDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private NiveauEcrit niveauEcrit;

	private NiveauOral niveauOral;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long langueId;

	private Long candidatId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
		
}

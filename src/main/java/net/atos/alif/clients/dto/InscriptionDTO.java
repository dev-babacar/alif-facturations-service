package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import net.atos.alif.clients.enums.StatutInscription;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.InscriptionClasseDTO;

/**
 * A InscriptionDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class InscriptionDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private Date dateInscription;

	private StatutInscription statut;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long candidatId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<InscriptionClasseDTO> inscriptionClasseList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

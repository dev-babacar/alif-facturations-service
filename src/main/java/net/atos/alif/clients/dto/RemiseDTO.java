package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.clients.enums.NatureRemise;
import net.atos.alif.clients.enums.StatutRemise;
import java.util.Date;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

/**
 * A RemiseDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class RemiseDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private NatureRemise natureRemise;

	private Float pourcentage;

	private StatutRemise statutRemise;

	private Date dateSoumission;

	private Date dateValidation;

	private boolean retroactivite;

	private String commentaires;

	private Date dateApplication;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long compteUtilisateurDemandeurId;

	private Long compteUtilisateurValidateurId;

	private Long inscriptionClasseId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
		
}

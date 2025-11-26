package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.lang.Short;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.RemiseSpecifiqueDTO;
import net.atos.alif.dto.ElementFactureDTO;

/**
 * A MensualiteDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class MensualiteDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private Short numero;

	private String libelle;

	private Date dateDebut;

	private Date dateFin;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long classeId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<RemiseSpecifiqueDTO> remiseSpecifiqueList = new ArrayList<>();

	private List<ElementFactureDTO> elementFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

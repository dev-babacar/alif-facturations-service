package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.dto.CaisseDTO;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.clients.dto.SupportDTO;

/**
 * A DeviseDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class DeviseDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String code;

	private String libelle;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	private Long paysId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<FactureDTO> factureList = new ArrayList<>();

	private List<SupportDTO> supportList = new ArrayList<>();
	//nouvelle ajout caisse
	private List<CaisseDTO> caisseList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

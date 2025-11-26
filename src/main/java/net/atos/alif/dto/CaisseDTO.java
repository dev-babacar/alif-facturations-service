package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import java.util.List;

import net.atos.alif.clients.dto.DeviseDTO;
import net.atos.alif.enums.ModePaiement;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.dto.CaisseDTO;
// GLOBAL_ONE_TO_MANY_IMPORT

/**
 * A CaisseDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class CaisseDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private BigDecimal soldeInitial;

	private ModePaiement type;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	//private List<CaisseDTO> caisseList;
	private DeviseDTO deviseDTO;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_PUBLIC_METHODS
	
	// GLOBAL_GETTERS_SETTERS
		
}

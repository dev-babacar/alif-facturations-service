package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import java.lang.Short;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.dto.ElementFactureDTO;

/**
 * A SupportDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class SupportDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String libelle;

	private BigDecimal prix;

	private Short quantiteEnStock;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long deviseId;

	private Long programmeId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<ElementFactureDTO> elementFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

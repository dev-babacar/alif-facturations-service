package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import net.atos.alif.enums.NatureElementFacture;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.dto.OperationFactureDTO;

/**
 * A ElementFactureDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ElementFactureDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private BigDecimal montant;

	private NatureElementFacture natureElement;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long supportId;

	private Long classeId;

	private Long mensualiteId;

	private Long factureId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<OperationFactureDTO> operationFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

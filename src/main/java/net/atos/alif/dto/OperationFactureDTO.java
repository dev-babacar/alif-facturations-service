package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import net.atos.alif.enums.NatureOperation;
import net.atos.alif.enums.ModePaiement;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

/**
 * A OperationFactureDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class OperationFactureDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private Date dateOperation;

	private NatureOperation natureOperation;

	private String commentaire;

	private ModePaiement modePaiement;

	private String reference;

	private BigDecimal montantAPercevoir;

	private BigDecimal montantPercu;

	private BigDecimal reliquat;

	private BigDecimal fraisAnnulation;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	private Long operationFactureId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long compteUtilisateurSaisiParId;

	private Long elementFactureId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	// Start user code
	private String matricule;
	// End user code
}

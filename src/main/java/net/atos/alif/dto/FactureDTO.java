package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;

import net.atos.alif.clients.dto.ApprenantDTO;
import net.atos.alif.enums.NatureFacture;
import net.atos.alif.enums.ModeGeneration;
import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.dto.ElementFactureDTO;

/**
 * A FactureDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class FactureDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String numero;

	private BigDecimal montant;

	private BigDecimal remise;

	private NatureFacture natureFacture;

	private ModeGeneration modeGeneration;

	private StatutFacture statutFacture;

	private StatutPaiement statutPaiement;

	private Date dateEmission;

	private Date dateEcheance;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long deviseId;

	private Long apprenantId;

	private ApprenantDTO apprenant;

	// Start user code
	private BigDecimal montantTotalPercu;
	private BigDecimal reliquat;

	// End user code

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<ElementFactureDTO> elementFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

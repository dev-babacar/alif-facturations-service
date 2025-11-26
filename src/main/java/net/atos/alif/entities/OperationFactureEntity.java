package net.atos.alif.entities;

import javax.persistence.*;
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
import net.atos.alif.entities.OperationFactureEntity;
// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.ElementFactureEntity;
// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A OperationFactureEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"OperationFacture\"")
public class OperationFactureEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"DATE_OPERATION\"")
	private Date dateOperation;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NATURE_OPERATION\"")
	private NatureOperation natureOperation;

	@Column(name="\"COMMENTAIRE\"")
	private String commentaire;

	@Enumerated(EnumType.STRING)
	@Column(name="\"MODE_PAIEMENT\"")
	private ModePaiement modePaiement;

	@Column(name="\"REFERENCE\"")
	private String reference;

	@Column(name="\"MONTANT_A_PERCEVOIR\"")
	private BigDecimal montantAPercevoir;

	@Column(name="\"MONTANT_PERCU\"")
	private BigDecimal montantPercu;

	@Column(name="\"RELIQUAT\"")
	private BigDecimal reliquat;

	@Column(name="\"FRAIS_ANNULATION\"")
	private BigDecimal fraisAnnulation;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "\"ID_OPERATION_ANNULEE\"", referencedColumnName = "\"ID\"")
	private OperationFactureEntity operationAnnuleeEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_SAISI_PAR\"")
	private Long compteUtilisateurSaisiParId;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_ELEMENT_FACTURE\"")
	private ElementFactureEntity elementFactureEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}

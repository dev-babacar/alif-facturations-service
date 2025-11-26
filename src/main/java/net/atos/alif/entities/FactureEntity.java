package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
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
import net.atos.alif.entities.ElementFactureEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A FactureEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Facture\"")
public class FactureEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"NUMERO\"")
	private String numero;

	@Column(name="\"MONTANT\"")
	private BigDecimal montant;

	@Column(name="\"REMISE\"")
	private BigDecimal remise;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NATURE_FACTURE\"")
	private NatureFacture natureFacture;

	@Enumerated(EnumType.STRING)
	@Column(name="\"MODE_GENERATION\"")
	private ModeGeneration modeGeneration;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT_FACTURE\"")
	private StatutFacture statutFacture;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT_PAIEMENT\"")
	private StatutPaiement statutPaiement;

	@Column(name="\"DATE_EMISSION\"")
	@Temporal(TemporalType.DATE)
	private Date dateEmission;

	@Column(name="\"DATE_ECHEANCE\"")
	@Temporal(TemporalType.DATE)
	private Date dateEcheance;

	@Column(name="\"DATE_SUPPRESSION\"")
	@Temporal(TemporalType.DATE)
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_DEVISE\"")
	private Long deviseId;

	@Column(name = "\"ID_APPRENANT\"")
	private Long apprenantId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "factureEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ElementFactureEntity> elementFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS

	
}

package net.atos.alif.entities;

import javax.persistence.*;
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
import net.atos.alif.entities.FactureEntity;
// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.OperationFactureEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A ElementFactureEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"ElementFacture\"")
public class ElementFactureEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"MONTANT\"")
	private BigDecimal montant;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NATURE_ELEMENT\"")
	private NatureElementFacture natureElement;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_SUPPORT\"")
	private Long supportId;

	@Column(name = "\"ID_CLASSE\"")
	private Long classeId;

	@Column(name = "\"ID_MENSUALITE\"")
	private Long mensualiteId;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_FACTURE\"")
	private FactureEntity factureEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "elementFactureEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<OperationFactureEntity> operationFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}

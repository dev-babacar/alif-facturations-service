package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import net.atos.alif.enums.ModePaiement;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A CaisseEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Caisse\"")
public class CaisseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"SOLDE_INITIAL\"")
	private BigDecimal soldeInitial;

	@Enumerated(EnumType.STRING)
	@Column(name="\"TYPE\"")
	private ModePaiement type;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLO
	// BAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_DEVISE\"")
	private Long deviseId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}

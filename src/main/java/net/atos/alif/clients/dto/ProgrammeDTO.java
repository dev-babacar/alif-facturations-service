package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.NiveauDTO;
import net.atos.alif.clients.dto.ObjectifDTO;
import net.atos.alif.clients.dto.SupportDTO;

/**
 * A ProgrammeDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ProgrammeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String titre;

	private String description;

	private BigDecimal fraisInscription;

	private String duree;

	private String uniteDuree;

	private String commentaireDuree;

	private String nombreSeance;

	private String dureeSeance;

	private String commentaireDureeSeance;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	private Long deviseId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<NiveauDTO> niveauList = new ArrayList<>();

	private List<ObjectifDTO> objectifList = new ArrayList<>();

	private List<SupportDTO> supportList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

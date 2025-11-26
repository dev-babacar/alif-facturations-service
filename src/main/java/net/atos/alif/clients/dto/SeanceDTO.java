package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.sql.Time;
import net.atos.alif.clients.enums.TypeSeance;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.HistoriqueSeanceDTO;

/**
 * A SeanceDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class SeanceDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String jour;

	private Time heureDebut;

	private Time heureFin;

	private TypeSeance typeSeance;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long classeId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<HistoriqueSeanceDTO> historiqueSeanceList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

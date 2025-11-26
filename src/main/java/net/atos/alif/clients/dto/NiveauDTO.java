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
import net.atos.alif.clients.dto.ClasseDTO;
import net.atos.alif.clients.dto.NiveauTypeTestDTO;
import net.atos.alif.clients.dto.ClassePersonnaliseeDTO;

/**
 * A NiveauDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class NiveauDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String code;

	private BigDecimal fraisInscription;

	private BigDecimal mensualite;

	private String prerequis;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	private Long deviseId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long programmeId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<ClasseDTO> classeList = new ArrayList<>();

	private List<NiveauTypeTestDTO> niveauTypeTestList = new ArrayList<>();

	private List<ClassePersonnaliseeDTO> classePersonnaliseeList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.clients.enums.StatutClassePersonnalisee;
import net.atos.alif.clients.enums.ModeClasse;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.ClassePersonnaliseeCandidatDTO;

/**
 * A ClassePersonnaliseeDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ClassePersonnaliseeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private StatutClassePersonnalisee statut;

	private ModeClasse mode;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long niveauId;

	private Long formateurId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<ClassePersonnaliseeCandidatDTO> classePersonnaliseeCandidatList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

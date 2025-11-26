package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import net.atos.alif.clients.enums.StatutFormateur;
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.clients.dto.PersonneDTO;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.ClasseDTO;
import net.atos.alif.clients.dto.ClassePersonnaliseeDTO;

/**
 * A FormateurDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class FormateurDTO extends PersonneDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private String matricule;

	private StatutFormateur statut;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	private Long stagiaireId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<ClasseDTO> classeList = new ArrayList<>();

	private List<ClassePersonnaliseeDTO> classePersonnaliseeList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

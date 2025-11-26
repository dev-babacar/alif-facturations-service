package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.clients.dto.PersonneDTO;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.InscriptionDTO;
import net.atos.alif.clients.dto.LangueCandidatDTO;
import net.atos.alif.clients.dto.ResultatTestDTO;
import net.atos.alif.clients.dto.ClassePersonnaliseeCandidatDTO;

/**
 * A CandidatDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class CandidatDTO extends PersonneDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private String etablissementFrequente;

	private String dureeEtude;

	private String profession;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<InscriptionDTO> inscriptionList = new ArrayList<>();

	private List<LangueCandidatDTO> langueCandidatList = new ArrayList<>();

	private List<ResultatTestDTO> resultatTestList = new ArrayList<>();

	private List<ClassePersonnaliseeCandidatDTO> classePersonnaliseeCandidatList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

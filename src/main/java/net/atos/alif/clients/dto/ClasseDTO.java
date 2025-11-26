package net.atos.alif.clients.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import net.atos.alif.clients.enums.StatutClasse;
import net.atos.alif.clients.enums.ModeClasse;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.InscriptionClasseDTO;
import net.atos.alif.clients.dto.SeanceDTO;
import net.atos.alif.clients.dto.MensualiteDTO;
import net.atos.alif.dto.ElementFactureDTO;

/**
 * A ClasseDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ClasseDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private Long id;

	private String code;

	private Date dateDebut;

	private Date dateFin;

	private StatutClasse statut;

	private ModeClasse mode;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	private Long classeId;

	private Long classePersonnaliseeId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	private Long niveauId;

	private Long stagiaireId;

	private Long formateurId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<InscriptionClasseDTO> inscriptionClasseList = new ArrayList<>();

	private List<SeanceDTO> seanceList = new ArrayList<>();

	private List<MensualiteDTO> mensualiteList = new ArrayList<>();

	private List<ElementFactureDTO> elementFactureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
		
}

package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FactureCreationSessionDTO implements Serializable {

    private String sessionId;

    private String etapeCourante; // "ETAPE_1", "ETAPE_2", "ETAPE_3"

    private InformationsGeneralesDTO informationsGenerales;

    private SaisieFactureDTO saisieFacture;

    private LocalDateTime dateCreation;

    private LocalDateTime derniereModification;
}
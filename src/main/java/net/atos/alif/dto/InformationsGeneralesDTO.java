package net.atos.alif.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//import net.atos.alif.enums.NatureFacture;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationsGeneralesDTO {

    // Données apprenant (à récupérer via alif-apprenants-service)
    @NotBlank(message = "Le matricule apprenant est obligatoire")
    @Pattern(regexp = "^A\\d{5}$", message = "Le matricule doit être au format A00001")

    @Email(message = "Format email invalide")
    private String email;

    @NotBlank(message = "Le matricule apprenant est obligatoire")
    @Pattern(regexp = "^A\\d{5}$", message = "Le matricule doit être au format A00001")
    private String matriculeApprenant;

    private String nomApprenant;
    private String prenomApprenant;
    private String adresseComplete;
    private String telPrincipal;

    // Données académiques (à récupérer via alif-classes-service)
    private String niveau;
    private String classe;
    private String programme;

    //@NotNull(message = "La nature de la facture est obligatoire")
/*    @JsonProperty("natureFacture")
    private NatureFacture natureFacture;*/

    @JsonProperty("natureFacture")
    private String natureFacture;
}
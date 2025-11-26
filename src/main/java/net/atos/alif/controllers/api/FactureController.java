package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import net.atos.alif.dto.OperationFactureDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.FactureDTO;

import java.math.BigDecimal;

import java.text.ParseException;
import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface FactureController {

        /**
         * @Operation On précise le résumé et la description de l'opération
         * @Responses Puis on spécifie les réponses possibles que le point de
         *            terminaison de l'API peut renvoyer
         *            y compris le code d'état HTTP et une description de chaque
         *            réponse.
         * @ApiResponse on précise le code d'état HTTP et une description de la réponse
         *              possible que le point de terminaison de l'API peut renvoyer.
         */
        @Operation(summary = "Create FactureDTO", description = "Create a new FactureDTO", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Created FactureDTO", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request")
        })
        @PostMapping(value = APP_API_ROOT + "/facture")
        ResponseEntity<FactureDTO> createFacture(@RequestBody FactureDTO factureDTO) throws Exception;

        /**
         *
         * */
        @Operation(summary = "Update FactureDTO", description = "Update a FactureDTO with new values", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Update a FactureDTO with new values", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request")
        })
        @PutMapping(value = APP_API_ROOT + "/facture")
        ResponseEntity<FactureDTO> updateFacture(@RequestBody FactureDTO factureDTO) throws Exception;

        /**
         * @Operation On précise le résumé et la description de l'opération
         * @Responses Puis on spécifie les réponses possibles que le point de
         *            terminaison de l'API peut renvoyer
         *            y compris le code d'état HTTP et une description de chaque
         *            réponse.
         * @ApiResponse on précise le code d'état HTTP et une description de la réponse
         *              possible que le point de terminaison de l'API peut renvoyer.
         */
        @Operation(summary = "Get all FactureDTOs", description = "Get a list of FactureDTOs", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a list of FactureDTO", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture")
        ResponseEntity<List<FactureDTO>> findAllFactures();

        /**
         * @Operation On précise le résumé et la description de l'opération
         * @Responses Puis on spécifie les réponses possibles que le point de
         *            terminaison de l'API peut renvoyer
         *            y compris le code d'état HTTP et une description de chaque
         *            réponse.
         * @ApiResponse on précise le code d'état HTTP et une description de la réponse
         *              possible que le point de terminaison de l'API peut renvoyer.
         */
        @Operation(summary = "Get a FactureDTO", description = "Get a FactureDTO with a given id", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given id", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/{id}")
        ResponseEntity<FactureDTO> findFactureById(@PathVariable Long id);

        /**
         * @Operation On précise le résumé et la description de l'opération
         * @Responses Puis on spécifie les réponses possibles que le point de
         *            terminaison de l'API peut renvoyer
         *            y compris le code d'état HTTP et une description de chaque
         *            réponse.
         * @ApiResponse on précise le code d'état HTTP et une description de la réponse
         *              possible que le point de terminaison de l'API peut renvoyer.
         */
        @Operation(summary = "Delete a FactureDTO", description = "Delete a FactureDTO with a given id", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Delete a FactureDTO with a given id", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @DeleteMapping(value = APP_API_ROOT + "/facture/{id}")
        void deleteFacture(@PathVariable Long id);

        // Start user code
        @Operation(summary = "Get a FactureDTO", description = "Get a FactureDTO with a given id", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given id", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/totalMontantPercu")
        ResponseEntity<Page<FactureDTO>> findAllMontantTotalPercuOperationFacture(Pageable pageable);

        @DeleteMapping(value = APP_API_ROOT + "/facture/archive/{id}")
        void archiveFacture(@PathVariable Long id);

        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by dateEmission and dateEcheance", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given id", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/filter_by_dateEch_dateEm")
        ResponseEntity<Page<FactureDTO>> filterByDate(@RequestParam String dateEmission,
                        @RequestParam String dateEcheance, Pageable pageable);






        // ON privilégie cette api pour la recherche standard
        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by keyWord", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given keyWord", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/keyWord_search/{keyWord}")
        ResponseEntity<Page<FactureDTO>> standardSearch(@PathVariable("keyWord") String keyWord, Pageable pageable);


        @GetMapping(value = APP_API_ROOT + "/facture/SearchMatricule/{matricule}")
        ResponseEntity<List<FactureDTO>> searchBycriteria(@PathVariable String matricule);

        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by apprenant's birthday", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given apprenant's birthday", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/searchBirth/{dateNaissance}")
        ResponseEntity<List<FactureDTO>> SearchByBirthday(@PathVariable("dateNaissance") String dateNaissance);


        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by apprenant's lastname", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given apprenant's lastname", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/name_search/{nom}")
        ResponseEntity<List<FactureDTO>> SearchByName(@PathVariable("nom") String nom);

        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by apprenant's Firstname", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given apprenant's Firstname", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/firstname_search/{prenom}")
        ResponseEntity<List<FactureDTO>> SearchByFirstName(@PathVariable("prenom") String prenom);


        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by a statutPaiement", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given statutPaiement", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/status_payment_filter")
        ResponseEntity<Page<FactureDTO>> filterFactureByStatutPaiement(@RequestParam StatutPaiement statutPaiement,Pageable pageable);

        @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by a statutFacture", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given statutFacture", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/status_facture_filter")
        ResponseEntity<List<FactureDTO>> filterByStatutFacture(@RequestParam StatutFacture statutFacture);


    @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by a list of statutPaiement", tags = "FactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given a list of statutPaiement", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/status_payment")
    ResponseEntity<Page<FactureDTO>> filterFactureByStatutPaiements(@RequestParam List<String> statutsPaiement,Pageable pageable);

    @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by a list of statutsFacture", tags = "FactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given a list of statutsFacture", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/status_fact")
    ResponseEntity<Page<FactureDTO>> filterFactureByStatutFactures(@RequestParam List<String> statutsFacture,Pageable pageable);

       

        @Operation(summary = "Get a list of FactureDTO", description = "Get a list FactureDTO with a given reliquats", tags = "FactureDTO")
        @ApiResponses(value = {
                @ApiResponse(responseCode = "201", description = "Get a list FactureDTO with a given reliquats", content = {
                        @Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class)) }),
                @ApiResponse(responseCode = "400", description = "Bad request"),
                @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/filter_facture_by_reliquat")
        ResponseEntity<Page<FactureDTO>> filterByReliquat(@RequestParam BigDecimal minReliquat,
                                                          @RequestParam BigDecimal maxReliquat,Pageable pageable);
 /*   @Operation(summary = "Get a list of FactureDTO", description = "Get a list FactureDTO with a given reliquats", tags = "FactureDTO")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a list FactureDTO with a given reliquats", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/filter_facture_reliquat")
    ResponseEntity<List<FactureDTO>> filterByReliquats(@RequestParam BigDecimal minReliquat,
                                                       @RequestParam BigDecimal maxReliquat);*/
        @Operation(summary = "Get a FactureDTO", description = "Get a FactureDTO with a given Numero", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given Numero", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/search_numero/{numero}")
        ResponseEntity<List<FactureDTO>> findFactureByNumero(@PathVariable String numero);

    @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO in advanced filter", tags = "FactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a FactureDTO in advanced filter", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/advancedFilter")
    ResponseEntity<Page<FactureDTO>> advancedFilter(@RequestParam List<String> statutPaiement, @RequestParam List<String> statutFacture,
                                                    @RequestParam String dateEmissionMin,@RequestParam String dateEmissionMax
            , @RequestParam String dateEcheanceMin,@RequestParam String dateEcheanceMax,
                                                    @RequestParam BigDecimal minReliquat, @RequestParam BigDecimal maxReliquat, Pageable pageable) throws ParseException;

    @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by dateEmission and dateEcheance", tags = "FactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given id", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/filter_by_dateEch_dateEm_Min_max")
    ResponseEntity<Page<FactureDTO>> filterBetweenDateEmission (@RequestParam String dateEmissionMin,@RequestParam String dateEmissionMax, Pageable pageable) throws ParseException;

    @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO filter by dateEmission and dateEcheance", tags = "FactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a FactureDTO with a given id", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/filter_by_dateEch_dateEch_Min_Max")
    ResponseEntity<Page<FactureDTO>> filterBetweenDateEcheance (@RequestParam String dateEcheanceMin,@RequestParam String dateEcheanceMax, Pageable pageable) throws ParseException;
    @Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO in advanced search", tags = "FactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a FactureDTO in advanced search", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/facture/advancedSearch")
    ResponseEntity<Page<FactureDTO>> advancedSearch(@RequestParam String nom, @RequestParam String prenom, @RequestParam String matricule, @RequestParam String numero, @RequestParam StatutPaiement statutPaiement, @RequestParam String dateNaissance,  @RequestParam StatutFacture statutFacture,Pageable pageable); //,Pageable pageable


        /*@Operation(summary = "Get list of FactureDTO ", description = "Get list of FactureDTO in advanced search", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get a FactureDTO in advanced search", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/advancedSearch_with_criteres")
        ResponseEntity<Page<FactureDTO>> advancedSearch1(@RequestParam String nom, @RequestParam String prenom,
                        @RequestParam String numero, @RequestParam BigDecimal reliquat,
                        @RequestParam String dateEmission, @RequestParam String dateNaissance,
                        @RequestParam String dateEcheance, Pageable pageable);*/
        /**
         * méthode qui calcule le nombre de facture total dans la BDD
         * contrat service
         * */

        @Operation(summary = "Get count of FactureDTO ", description = "Get count of FactureDTO b", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get count of FactureDTO", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/countFacture")
        ResponseEntity<Long> countFact();

        @Operation(summary = "Get count of FactureDTO by statutPaiement ", description = "Get count of FactureDTO by statutPaiement", tags = "FactureDTOs")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "201", description = "Get count of FactureDTO by statutPaiement", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = FactureDTO.class)) }),
                        @ApiResponse(responseCode = "400", description = "Bad request"),
                        @ApiResponse(responseCode = "404", description = "FactureDTO Not Found", content = @Content())
        })
        @GetMapping(value = APP_API_ROOT + "/facture/countFactureByStatut")
        ResponseEntity<Long> countFactPerStatutPayment(@RequestParam String statutPaiement);

        /**
         * méthode qui calcule le nombre de facture par statutpaiement dans la BDD
         * contrat service
         * */
        //Get All Reliquat
        @GetMapping(value = APP_API_ROOT + "/facture/reliquat")
        ResponseEntity<Long> countFactureReliquats();

        //Le nombre total de remise
        @GetMapping(value = APP_API_ROOT + "/facture/remise")
        ResponseEntity<Long> countFactureRemise();

        //Compter le facture par date de suppression
        @GetMapping(value = APP_API_ROOT + "/facture/countfacturebydatesupression")
        ResponseEntity<Long> countFactureByDateSupression();

        // End user code

}

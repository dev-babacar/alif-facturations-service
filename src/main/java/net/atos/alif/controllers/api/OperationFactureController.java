package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import net.atos.alif.dto.FactureDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.OperationFactureDTO;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface OperationFactureController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create OperationFactureDTO", description = "Create a new OperationFactureDTO", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created OperationFactureDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/operationFacture")
    ResponseEntity<OperationFactureDTO> createOperationFacture(@RequestBody OperationFactureDTO operationFactureDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update OperationFactureDTO", description = "Update a OperationFactureDTO with new values", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a OperationFactureDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/operationFacture")
    ResponseEntity<OperationFactureDTO> updateOperationFacture(@RequestBody OperationFactureDTO operationFactureDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all OperationFactureDTOs", description = "Get a list of OperationFactureDTOs", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of OperationFactureDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/operationFacture")
    ResponseEntity<List<OperationFactureDTO>> findAllOperationFactures();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a OperationFactureDTO", description = "Get a OperationFactureDTO with a given id", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a OperationFactureDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/operationFacture/{id}")
    ResponseEntity<OperationFactureDTO> findOperationFactureById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a OperationFactureDTO", description = "Delete a OperationFactureDTO with a given id", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a OperationFactureDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/operationFacture/{id}")
    void deleteOperationFacture(@PathVariable Long id);

    // Start user code
    /**
     *
     * */
    @Operation(summary = "Create OperationFactureDTO", description = "Create a new OperationFactureDTO", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created  List of OperationFactureDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @PostMapping(value = APP_API_ROOT + "/operationFacture/grouped")
    ResponseEntity<List<OperationFactureDTO>> createOperationFactureGrouped(@RequestBody List<OperationFactureDTO> operationFactureDTOList) throws Exception;
    // End user code

    // Start user code
    @Operation(summary = "Get a list of OperationFactureDTO", description = "Get a list OperationFactureDTO with a given reliquats", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list OperationFactureDTO with a given reliquats", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/operationFacture/{minReliquat}/{maxReliquat}")
    ResponseEntity<List<OperationFactureDTO>> filterByReliquat(@RequestParam BigDecimal minReliquat, BigDecimal maxReliquat);
    // End user code

    @Operation(summary = "Get all OperationFactureDTOs", description = "Get a list of OperationFactureDTOs", tags = "OperationFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of OperationFactureDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/operationFacture/Alloperations")
    ResponseEntity<Page<Map<String, Object>>> getAdditionalData(Pageable pageable);

    @Operation(summary = "Get list of OperationFactureDTOs ", description = "Get list of OperationFactureDTOs filter by a list of modePaiement", tags = "OperationFactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a OperationFactureDTOs with a given a list of modePaiement", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO" +
                    "" +
                    " Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/operationFacture/mode_payment")
    ResponseEntity<List<Map<String, Object>>> filterFactureByModePaiements(@RequestParam List<String> modePaiement);

    @Operation(summary = "Get list of OperationFactureDTOs ", description = "Get list of OperationFactureDTOs filter ", tags = "OperationFactureDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Get a OperationFactureDTOs ", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = OperationFactureDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "OperationFactureDTO" +
                    "" +
                    " Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/operationFacture/advancedFilter")
    ResponseEntity<Page<Map<String, Object>>> advancedFilter(@RequestParam List<String> modePaiement, @RequestParam List<String> natureOperation,
                                                    @RequestParam String dateOpMin,@RequestParam String dateOpMax,
                                                    @RequestParam BigDecimal minReliquat, @RequestParam BigDecimal maxReliquat, Pageable pageable) throws ParseException;

}

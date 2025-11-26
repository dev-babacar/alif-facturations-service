package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.CaisseDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface CaisseController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create CaisseDTO", description = "Create a new CaisseDTO", tags = "CaisseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created CaisseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CaisseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/Caisse")
    ResponseEntity<CaisseDTO> createCaisse(@RequestBody CaisseDTO caisseDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update CaisseDTO", description = "Update a CaisseDTO with new values", tags = "CaisseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a CaisseDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CaisseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/Caisse")
    ResponseEntity<CaisseDTO> updateCaisse(@RequestBody CaisseDTO caisseDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all CaisseDTOs", description = "Get a list of CaisseDTOs", tags = "CaisseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of CaisseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CaisseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CaisseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/Caisse")
    ResponseEntity<List<CaisseDTO>> findAllCaisses();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a CaisseDTO", description = "Get a CaisseDTO with a given id", tags = "CaisseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a CaisseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CaisseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CaisseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/Caisse/{id}")
    ResponseEntity<CaisseDTO> findCaisseById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a CaisseDTO", description = "Delete a CaisseDTO with a given id", tags = "CaisseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a CaisseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CaisseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CaisseDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/Caisse/{id}")
    void deleteCaisse(@PathVariable Long id);
	
	// Start user code
	
	// End user code
}

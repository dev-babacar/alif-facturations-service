package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ElementFactureDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ElementFactureController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ElementFactureDTO", description = "Create a new ElementFactureDTO", tags = "ElementFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ElementFactureDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ElementFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/elementFacture")
    ResponseEntity<ElementFactureDTO> createElementFacture(@RequestBody ElementFactureDTO elementFactureDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ElementFactureDTO", description = "Update a ElementFactureDTO with new values", tags = "ElementFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ElementFactureDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ElementFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/elementFacture")
    ResponseEntity<ElementFactureDTO> updateElementFacture(@RequestBody ElementFactureDTO elementFactureDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ElementFactureDTOs", description = "Get a list of ElementFactureDTOs", tags = "ElementFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ElementFactureDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ElementFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ElementFactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/elementFacture")
    ResponseEntity<List<ElementFactureDTO>> findAllElementFactures();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ElementFactureDTO", description = "Get a ElementFactureDTO with a given id", tags = "ElementFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ElementFactureDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ElementFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ElementFactureDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/elementFacture/{id}")
    ResponseEntity<ElementFactureDTO> findElementFactureById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ElementFactureDTO", description = "Delete a ElementFactureDTO with a given id", tags = "ElementFactureDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ElementFactureDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ElementFactureDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ElementFactureDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/elementFacture/{id}")
    void deleteElementFacture(@PathVariable Long id);
}

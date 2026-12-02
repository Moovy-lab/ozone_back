/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oryon.springboot.ozone.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import oryon.springboot.ozone.DTO.CategoryRequest;
import oryon.springboot.ozone.DTO.MeResponse;
import oryon.springboot.ozone.error.ErrorResponse;
import oryon.springboot.ozone.service.CatalogueService;
import oryon.springboot.ozone.entities.Category;
import java.util.List;

/**
 *
 * @author zongoghost
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@Tag(name = "Catalogue", description = "Accès public : catégories, produits, groupes")
public class CatalogueController {
    
    private final CatalogueService catalogueService;
    
    
    @GetMapping("/categories")
    @Operation(summary = "Récupérer tous les catégories")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Category",
                    content = @Content(schema = @Schema(implementation = CategoryRequest.class))),
            @ApiResponse(responseCode = "404", description = "Ressources categories indisponibles",
                    content = @Content(schema = @Schema(implementation = oryon.springboot.ozone.DTO.ErrorResponse.class)))
    })
    public List<Category> getAllCategory(){
        return catalogueService.findAllCAtegory();
    };
    
    
}

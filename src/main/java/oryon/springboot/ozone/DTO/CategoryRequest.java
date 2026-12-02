/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package oryon.springboot.ozone.DTO;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

/**
 *
 * @author zongoghost
 */
public record CategoryRequest(

        UUID id,
    
        @NotBlank(message = "Le nom de la catégorie est obligatoire")
        @JsonProperty("category_name")
        String categoryName,
        
        String slug,
        String icon,
        
        Integer product_icon

        
){}

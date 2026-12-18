/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oryon.springboot.ozone.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import oryon.springboot.ozone.repository.CategoryRepository;
import oryon.springboot.ozone.repository.UserRepository;
import oryon.springboot.ozone.entities.Category;
import java.util.List;
import oryon.springboot.ozone.exception.DataNotFoundException;

/**
 *
 * @author zongoghost
 */

@Service
@RequiredArgsConstructor
public class CatalogueService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CategoryRepository categoryRepository;
    
    @Value("${app.env:dev}")
    private String appEnv;
    
    public List<Category> findAllCAtegory(){
        List<Category> categories = categoryRepository.findAll();
        if(categories.isEmpty()){
            throw new DataNotFoundException("La liste des catégories est vide");
        }
        return categories;
    }
}

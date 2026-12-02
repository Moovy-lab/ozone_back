/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package oryon.springboot.ozone.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import oryon.springboot.ozone.entities.Category;

/**
 *
 * @author zongoghost
 */
public interface CategoryRepository extends JpaRepository<Category, UUID>{
 
}

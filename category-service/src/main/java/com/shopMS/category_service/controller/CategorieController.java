package com.shopMS.category_service.controller;

import com.shopMS.category_service.DTO.CategorieDTO;
import com.shopMS.category_service.Services.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategorieController {
    @Autowired
    private CategorieService categorieService;

    @PostConstruct
    public void init() {
        System.out.println("CategorieController detected!");
    }
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }


    @GetMapping("/test")
    public String test() {
        return "API is working!";
    }
    @GetMapping
    public List<CategorieDTO> showCategorieView() {
        return categorieService.getAllCategories();
    }
    @PostMapping
    public CategorieDTO addCategorie(@RequestBody CategorieDTO categorieDTO){
        return categorieService.createCategorie(categorieDTO);
    }
    @GetMapping("/{id}")
    public CategorieDTO getCategorieById(@PathVariable Long id){
        return categorieService.getCategorieById(id);
    }
    @PutMapping("/{id}")
    public CategorieDTO updateCategorie(@PathVariable Long id,@RequestBody CategorieDTO categorieDTO){
        return categorieService.updateCategorie(id,categorieDTO);
    }
    @DeleteMapping("/{id}")
    public void deleteCategorie(@PathVariable Long id){
        categorieService.deleteCategorie(id);
    }
}
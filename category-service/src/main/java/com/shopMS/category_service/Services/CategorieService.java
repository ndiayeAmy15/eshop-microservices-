package com.shopMS.category_service.Services;

import com.shopMS.category_service.DTO.CategorieDTO;

import java.util.List;

public interface CategorieService {
    List<CategorieDTO> getAllCategories();
    CategorieDTO getCategorieById(Long id);
    CategorieDTO createCategorie(CategorieDTO CategorieDTO);
    CategorieDTO updateCategorie(Long id, CategorieDTO categorieDTO);
    void deleteCategorie(Long id);
}

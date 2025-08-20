package com.shopMS.category_service.Services.Impl;

import com.shopMS.category_service.DTO.CategorieDTO;
import com.shopMS.category_service.Entities.CategorieEntities;
import com.shopMS.category_service.dao.CategorieRepository;
import com.shopMS.category_service.Services.CategorieService;
import com.shopMS.category_service.mapping.Categoriemapper;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@CacheConfig(cacheNames = "categorie")
public class CategorieServiceImpl implements CategorieService {

    private  CategorieRepository categorieRepository;
    private  Categoriemapper categoriemapper;



    public CategorieServiceImpl(CategorieRepository categorieRepository,Categoriemapper categoriemapper) {
        this.categorieRepository = categorieRepository;
        this.categoriemapper=categoriemapper;
    }


    @Override
    public List<CategorieDTO> getAllCategories() {
        return categorieRepository.findAll()
                .stream()
                .map(categoriemapper::toCategorieDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategorieDTO getCategorieById(Long id) {
       return categoriemapper.toCategorieDto(categorieRepository.findById(id).orElseThrow(() -> new RuntimeException("Catégorie introuvable avec l'id : " + id)));

    }

    @Override
    public CategorieDTO createCategorie(CategorieDTO categorieDTO) {
        return categoriemapper.toCategorieDto(categorieRepository.save(categoriemapper.fromCategorieDto(categorieDTO)));

    }

    @Override
    public CategorieDTO updateCategorie(Long id, CategorieDTO categorieDTO) {
        CategorieEntities categorierecherche = categorieRepository.findById(id).orElseThrow(() -> new RuntimeException("Catégorie introuvable avec l'id : " + id));
        categorierecherche.setNom(categorieDTO.getNom());
        return categoriemapper.toCategorieDto(categorieRepository.save(categorierecherche));
    }

    @Override
    public void deleteCategorie(Long id) {
        categorieRepository.deleteById(id);
    }
}

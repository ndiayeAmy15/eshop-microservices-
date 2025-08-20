     package com.shopMS.category_service.mapping;

     import com.shopMS.category_service.DTO.CategorieDTO;
     import com.shopMS.category_service.Entities.CategorieEntities;
     import org.mapstruct.Mapper;
     @Mapper(componentModel = "spring")
     public interface Categoriemapper {
          CategorieDTO toCategorieDto(CategorieEntities categorie);

          CategorieEntities fromCategorieDto(CategorieDTO categorieDTO);

     }

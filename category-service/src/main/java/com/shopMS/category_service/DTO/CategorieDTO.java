package com.shopMS.category_service.DTO;

import java.util.List;
import lombok.*;


public class CategorieDTO {
    private Long id;
    private String nom;
    private List<Long> productIds;

    public CategorieDTO(Long id, String nom, List<Long> productIds) {
        this.id = id;
        this.nom = nom;
        this.productIds = productIds;
    }

    public CategorieDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public void setProductIds(List<Long> productIds) {
        this.productIds = productIds;
    }
}

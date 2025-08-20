package com.shopMS.product_service.DTO;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ProductDTO {
    private Long id;
    private String nom;
    private String description;
    private double prix;
    private int quantite;
    private Long categorieId;
}

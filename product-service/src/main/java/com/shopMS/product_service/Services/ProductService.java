package com.shopMS.product_service.Services;

import com.shopMS.product_service.DTO.ProductDTO;

import java.util.List;

public interface ProductService {
    List<ProductDTO> getAllProduits();
    ProductDTO getProduitById(Long id);
    ProductDTO createProduit(ProductDTO productDTO);
    ProductDTO updateProduit(Long id, ProductDTO roductDTO);
    void deleteProduit(Long id);
}

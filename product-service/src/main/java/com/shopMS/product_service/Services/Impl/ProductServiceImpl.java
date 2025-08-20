package com.shopMS.product_service.Services.Impl;

import com.shopMS.product_service.DTO.ProductDTO;
import com.shopMS.product_service.Entities.ProductEntitie;
import com.shopMS.product_service.Services.ProductService;
import com.shopMS.product_service.Repository.ProduitRepository;
import com.shopMS.product_service.mapping.ProductMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    private ProduitRepository produitRepository;
    private ProductMapper productMapper;

    public ProductServiceImpl(ProduitRepository produitRepository, ProductMapper productMapper) {
        this.produitRepository = produitRepository;
        this.productMapper = productMapper;
    }

    @Override
    public List<ProductDTO> getAllProduits() {

        return produitRepository.findAll().stream().map(productMapper::toProductDTo).collect(Collectors.toList());

    }

    @Override
    public ProductDTO getProduitById(Long id) {
        return productMapper.toProductDTo(produitRepository.findById(id).orElseThrow(() -> new RuntimeException("produit introuvable avec l'id : " + id)));
    }

    @Override
    public ProductDTO createProduit(ProductDTO productDTO) {
        return productMapper.toProductDTo(produitRepository.save(productMapper.fromProductDTO(productDTO)));

    }

    @Override
    public ProductDTO updateProduit(Long id, ProductDTO productDTO) {
         ProductDTO productDTOUp =  getProduitById(id);
        productDTOUp.setNom(productDTO.getNom());
        productDTOUp.setPrix(productDTO.getPrix());
        productDTOUp.setQuantite(productDTO.getQuantite());
        productDTOUp.setDescription(productDTO.getDescription());
        productDTOUp.setCategorieId(productDTO.getCategorieId());
        return productMapper.toProductDTo(produitRepository.save(productMapper.fromProductDTO(productDTOUp)));
    }

    @Override
    public void deleteProduit(Long id) {
         produitRepository.deleteById(id);

    }
}

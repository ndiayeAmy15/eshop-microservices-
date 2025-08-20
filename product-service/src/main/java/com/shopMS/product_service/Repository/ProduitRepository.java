package com.shopMS.product_service.Repository;


import com.shopMS.product_service.Entities.ProductEntitie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProduitRepository extends JpaRepository<ProductEntitie,Long> {

}

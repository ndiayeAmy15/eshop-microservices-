package com.shopMS.category_service.dao;

import com.shopMS.category_service.Entities.CategorieEntities;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<CategorieEntities,Long> { }


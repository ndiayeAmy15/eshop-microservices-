package com.shopMS.product_service.mapping;
import com.shopMS.product_service.Entities.ProductEntitie;
import org.mapstruct.Mapper;
import com.shopMS.product_service.DTO.ProductDTO;
@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO toProductDTo(ProductEntitie productEntitie);
    ProductEntitie  fromProductDTO(ProductDTO productDTO);
}

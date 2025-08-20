    package com.shopMS.order_service.clientFeign;

    import com.shopMS.order_service.DTO.Product;
    import org.springframework.cloud.openfeign.FeignClient;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;

    @FeignClient(name = "product-service", url = "http://localhost:8082/products")
    public interface ProductClient {
        @GetMapping("/{id}")
        Product getProductById(@PathVariable("id") Long id);
    }

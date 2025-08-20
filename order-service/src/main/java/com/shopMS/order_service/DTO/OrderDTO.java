package com.shopMS.order_service.DTO;
import java.time.LocalDateTime;
import java.util.List;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class OrderDTO {
    private Long id;

    private LocalDateTime dateCommande;
    private double montant;
    private Long utilisateurId;
    private List<Long> productIds;

    private List<Product> products;

    public OrderDTO(Long id, LocalDateTime dateCommande, List<Product> products) {
        this.id = id;
        this.dateCommande = dateCommande;
        this.products = products;
    }
}

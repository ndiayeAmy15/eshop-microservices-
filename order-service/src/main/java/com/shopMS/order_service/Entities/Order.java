package com.shopMS.order_service.Entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateCommande;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;
    private double montant;

    // Remplace la relation ManyToMany par une liste d'IDs
    @ElementCollection
    @CollectionTable(
            name = "order_products",
            joinColumns = @JoinColumn(name = "order_id")
    )
    @Column(name = "product_id")
    private List<Long> productIds;


}

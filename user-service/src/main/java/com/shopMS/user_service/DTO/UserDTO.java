package com.shopMS.user_service.DTO;

import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;

    private String nom;
    private String email;
    private String motDePasse;
    private List<Long> orderId;
}

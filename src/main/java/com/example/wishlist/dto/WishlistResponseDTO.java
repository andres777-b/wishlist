package com.example.wishlist.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WishlistResponseDTO {

    private Long id;
    private String productName;
    private Integer quantity;
    private Boolean outOfStock;

}

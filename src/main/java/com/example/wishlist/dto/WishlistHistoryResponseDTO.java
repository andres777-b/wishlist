package com.example.wishlist.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WishlistHistoryResponseDTO {

    private Long id;

    private String username;

    private String productName;

    private String action;

    private Integer quantity;

    private LocalDate createdAt;

}

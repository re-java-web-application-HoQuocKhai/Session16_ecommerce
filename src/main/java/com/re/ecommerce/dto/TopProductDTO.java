package com.re.ecommerce.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class TopProductDTO {
    private Long productId;
    private String productName;
    private String imageUrl;
    private Long totalSold;
}

package com.re.ecommerce.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class CheckoutDTO {
    private String shippingName;
    private String shippingPhone;
    private String shippingAddress;
}

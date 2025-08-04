package com.pos.pos.payload.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerRequest {

    private String name;
    private String email;
    private String phone;
    private Integer loyaltyPoints;

}

package com.pt79.crud_auth.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EditCustomerRequest {
    private String name;
    private String email;
    private String phone;
}

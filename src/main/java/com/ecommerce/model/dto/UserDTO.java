package com.ecommerce.model.dto;

import lombok.Data;

@Data
public class UserDTO {

    private Integer id;
    private String email;
    private String name;
    private String role;
}
package com.coc.cloudstorage.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateRoleRequest {

    @NotBlank
    private String name;

    public CreateRoleRequest() {}

    public String getName() {
        return name;
    }
}

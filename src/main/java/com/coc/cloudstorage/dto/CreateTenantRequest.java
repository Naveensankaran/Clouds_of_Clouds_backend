package com.coc.cloudstorage.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateTenantRequest {

    @NotBlank
    private String name;

    public CreateTenantRequest() {}

    public String getName() {
        return name;
    }
}

package com.coc.cloudstorage.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateTenantRequest {

    @NotBlank
    private String name;

    private boolean active;

    public UpdateTenantRequest() {}

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }
}

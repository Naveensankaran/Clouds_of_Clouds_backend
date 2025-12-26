package com.coc.cloudstorage.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateUserRequest {

    @NotBlank
    private String name;

    private boolean active;

    public UpdateUserRequest() {}

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }
}

package com.coc.cloudstorage.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateProfileRequest {

    @NotBlank
    private String name;

    public UpdateProfileRequest() {}

    public String getName() {
        return name;
    }
}

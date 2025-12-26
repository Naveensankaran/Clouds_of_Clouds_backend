package com.coc.cloudstorage.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.Set;

public class AssignRolesRequest {

    @NotEmpty
    private Set<String> roles;

    public AssignRolesRequest() {}

    public Set<String> getRoles() {
        return roles;
    }
}

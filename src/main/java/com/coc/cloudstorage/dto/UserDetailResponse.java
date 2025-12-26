package com.coc.cloudstorage.dto;

import java.util.Set;

public class UserDetailResponse {

    private Long id;
    private String name;
    private String email;
    private boolean active;
    private Set<String> roles;

    public UserDetailResponse(Long id,
                              String name,
                              String email,
                              boolean active,
                              Set<String> roles) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.active = active;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public Set<String> getRoles() {
        return roles;
    }
}

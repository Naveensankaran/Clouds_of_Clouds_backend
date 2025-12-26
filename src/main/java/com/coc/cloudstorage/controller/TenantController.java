package com.coc.cloudstorage.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coc.cloudstorage.dto.CreateTenantRequest;
import com.coc.cloudstorage.dto.TenantResponse;
import com.coc.cloudstorage.dto.TenantUserResponse;
import com.coc.cloudstorage.dto.UpdateTenantRequest;
import com.coc.cloudstorage.service.TenantService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @PostMapping
    public ResponseEntity<TenantResponse> createTenant(
            @Valid @RequestBody CreateTenantRequest request) {

        return ResponseEntity.ok(tenantService.createTenant(request));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TenantResponse> getTenant(
            @PathVariable Long id) {

        return ResponseEntity.ok(tenantService.getTenantById(id));
    }
    
    @GetMapping("/{id}/users")
    public ResponseEntity<List<TenantUserResponse>> getTenantUsers(
            @PathVariable Long id) {

        return ResponseEntity.ok(tenantService.getTenantUsers(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TenantResponse> updateTenant(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTenantRequest request) {

        return ResponseEntity.ok(tenantService.updateTenant(id, request));
    }
}

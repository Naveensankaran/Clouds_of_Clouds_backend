package com.coc.cloudstorage.controller;

import com.coc.cloudstorage.service.PermissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/permissions")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping
    public ResponseEntity<List<String>> listPermissions() {
        return ResponseEntity.ok(permissionService.getAllPermissions());
    }
}

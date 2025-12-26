package com.coc.cloudstorage.controller;

import com.coc.cloudstorage.entity.Role;
import com.coc.cloudstorage.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody com.coc.cloudstorage.dto.CreateRoleRequest request) {
        return ResponseEntity.ok(roleService.createRole(request.getName()));
    }

    @GetMapping
    public ResponseEntity<List<Role>> listRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }
}

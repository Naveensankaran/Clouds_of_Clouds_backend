package com.coc.cloudstorage.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coc.cloudstorage.dto.AssignRolesRequest;
import com.coc.cloudstorage.dto.UpdateUserRequest;
import com.coc.cloudstorage.dto.UserDetailResponse;
import com.coc.cloudstorage.dto.UserListResponse;
import com.coc.cloudstorage.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("/{id}/roles")
    public ResponseEntity<String> assignRoles(
            @PathVariable Long id,
            @Valid @RequestBody AssignRolesRequest request) {

        userService.assignRoles(id, request.getRoles());
        return ResponseEntity.ok("Roles assigned successfully");
    }
    
    @GetMapping
    public ResponseEntity<List<UserListResponse>> listUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserDetailResponse> getUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(userService.getUserById(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<UserDetailResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(userService.updateUser(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> disableUser(@PathVariable Long id) {

        userService.disableUser(id);
        return ResponseEntity.ok("User disabled successfully");
    }
}

package com.coc.cloudstorage.service;

import java.util.List;
import java.util.Set;

import com.coc.cloudstorage.dto.UpdateUserRequest;
import com.coc.cloudstorage.dto.UserDetailResponse;
import com.coc.cloudstorage.dto.UserListResponse;

public interface UserService {

    void assignRoles(Long userId, Set<String> roleNames);
    List<UserListResponse> getAllUsers();
    UserDetailResponse getUserById(Long userId); 
    UserDetailResponse updateUser(Long userId, UpdateUserRequest request);
    void disableUser(Long userId);
}
package com.coc.cloudstorage.service;

import com.coc.cloudstorage.dto.ChangePasswordRequest;
import com.coc.cloudstorage.dto.RegisterRequest;
import com.coc.cloudstorage.dto.UpdateProfileRequest;
import com.coc.cloudstorage.dto.UserResponse;
import com.coc.cloudstorage.entity.User;

public interface AuthService {

    User register(RegisterRequest request);

    UserResponse getCurrentUser();
    
    void changePassword(ChangePasswordRequest request);

    UserResponse updateProfile(UpdateProfileRequest request);
    
    
}

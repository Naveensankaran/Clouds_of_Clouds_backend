package com.coc.cloudstorage.serviceImpl;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.coc.cloudstorage.dto.ChangePasswordRequest;
import com.coc.cloudstorage.dto.RegisterRequest;
import com.coc.cloudstorage.dto.UpdateProfileRequest;
import com.coc.cloudstorage.dto.UserResponse;
import com.coc.cloudstorage.entity.User;
import com.coc.cloudstorage.exception.BadRequestException;
import com.coc.cloudstorage.exception.UnauthorizedException;
import com.coc.cloudstorage.repository.UserRepository;
import com.coc.cloudstorage.service.AuthService;
import com.coc.cloudstorage.util.PasswordUtil;
import com.coc.cloudstorage.util.SecurityUtil;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public User register(RegisterRequest request) {

        userRepository.findByEmail(request.getEmail())
                .ifPresent(u -> {
                    throw new BadRequestException("Email already registered");
                });

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(PasswordUtil.hash(request.getPassword(), passwordEncoder));

        return userRepository.save(user);
    }
    
    @Override
    public UserResponse getCurrentUser() {

        String email = SecurityUtil.getCurrentUserEmail();

        if (email == null || email.equals("anonymousUser")) {
            throw new UnauthorizedException("User not authenticated");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UnauthorizedException("User not found"));

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
    
    @Override
    public void changePassword(ChangePasswordRequest request) {

        String email = SecurityUtil.getCurrentUserEmail();

        if (email == null || email.equals("anonymousUser")) {
            throw new UnauthorizedException("User not authenticated");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("User not found"));

        // 🔒 Verify old password
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new UnauthorizedException("Old password is incorrect");
        }

        // 🔐 Save new password
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    
    @Override
    public UserResponse updateProfile(UpdateProfileRequest request) {

        String email = SecurityUtil.getCurrentUserEmail();

        if (email == null || email.equals("anonymousUser")) {
            throw new UnauthorizedException("User not authenticated");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("User not found"));

        user.setName(request.getName());
        userRepository.save(user);

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

   
}

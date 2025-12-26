package com.coc.cloudstorage.serviceImpl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.coc.cloudstorage.dto.UpdateUserRequest;
import com.coc.cloudstorage.dto.UserDetailResponse;
import com.coc.cloudstorage.dto.UserListResponse;
import com.coc.cloudstorage.entity.Role;
import com.coc.cloudstorage.entity.User;
import com.coc.cloudstorage.exception.BadRequestException;
import com.coc.cloudstorage.exception.ResourceNotFoundException;
import com.coc.cloudstorage.repository.RoleRepository;
import com.coc.cloudstorage.repository.UserRepository;
import com.coc.cloudstorage.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public void assignRoles(Long userId, Set<String> roleNames) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Set<Role> roles = new HashSet<>();

        for (String roleName : roleNames) {
            Role role = roleRepository.findByName(roleName)
                    .orElseThrow(() ->
                            new BadRequestException("Role not found: " + roleName));
            roles.add(role);
        }

        user.setRoles(roles);
        userRepository.save(user);
    }
    
    @Override
    public List<UserListResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> new UserListResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.isActive()
                ))
                .collect(Collectors.toList());
    }
    
    @Override
    public UserDetailResponse getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Set<String> roleNames = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        return new UserDetailResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.isActive(),
                roleNames
        );
    }
    
    @Override
    public UserDetailResponse updateUser(Long userId, UpdateUserRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        user.setName(request.getName());
        user.setActive(request.isActive());

        userRepository.save(user);

        Set<String> roleNames = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        return new UserDetailResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.isActive(),
                roleNames
        );
    }
    
    @Override
    public void disableUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if (!user.isActive()) {
            throw new BadRequestException("User is already disabled");
        }

        user.setActive(false);
        userRepository.save(user);
    }
    
    
}

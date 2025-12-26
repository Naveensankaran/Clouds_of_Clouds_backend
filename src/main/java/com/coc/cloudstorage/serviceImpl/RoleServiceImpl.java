package com.coc.cloudstorage.serviceImpl;

import com.coc.cloudstorage.entity.Role;
import com.coc.cloudstorage.repository.RoleRepository;
import com.coc.cloudstorage.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Role createRole(String roleName) {

        roleRepository.findByName(roleName)
                .ifPresent(r -> {
                    throw new RuntimeException("Role already exists");
                });

        Role role = new Role(roleName);
        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}

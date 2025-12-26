package com.coc.cloudstorage.service;

import com.coc.cloudstorage.entity.Role;

import java.util.List;

public interface RoleService {

    Role createRole(String roleName);

    List<Role> getAllRoles();
}

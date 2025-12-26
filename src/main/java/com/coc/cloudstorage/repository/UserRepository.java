package com.coc.cloudstorage.repository;

import java.util.*;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coc.cloudstorage.entity.Tenant;
import com.coc.cloudstorage.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    
    List<User> findByTenant(Tenant tenant);
}

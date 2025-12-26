package com.coc.cloudstorage.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.coc.cloudstorage.dto.CreateTenantRequest;
import com.coc.cloudstorage.dto.TenantResponse;
import com.coc.cloudstorage.dto.TenantUserResponse;
import com.coc.cloudstorage.dto.UpdateTenantRequest;
import com.coc.cloudstorage.entity.Tenant;
import com.coc.cloudstorage.entity.User;
import com.coc.cloudstorage.exception.BadRequestException;
import com.coc.cloudstorage.exception.ResourceNotFoundException;
import com.coc.cloudstorage.repository.TenantRepository;
import com.coc.cloudstorage.repository.UserRepository;
import com.coc.cloudstorage.service.TenantService;

@Service
public class TenantServiceImpl implements TenantService {

	private final TenantRepository tenantRepository;
    private final UserRepository userRepository;

    public TenantServiceImpl(TenantRepository tenantRepository,
                             UserRepository userRepository) {
        this.tenantRepository = tenantRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TenantResponse createTenant(CreateTenantRequest request) {

        tenantRepository.findByName(request.getName())
                .ifPresent(t -> {
                    throw new BadRequestException("Tenant already exists");
                });

        Tenant tenant = new Tenant();
        tenant.setName(request.getName());

        Tenant savedTenant = tenantRepository.save(tenant);

        return new TenantResponse(
                savedTenant.getId(),
                savedTenant.getName(),
                savedTenant.isActive()
        );
    }
    
    @Override
    public TenantResponse getTenantById(Long tenantId) {

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found"));

        return new TenantResponse(
                tenant.getId(),
                tenant.getName(),
                tenant.isActive()
        );
    }
    
    
    @Override
    public TenantResponse updateTenant(Long tenantId, UpdateTenantRequest request) {

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found"));

        // Prevent duplicate tenant names
        tenantRepository.findByName(request.getName())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(tenantId)) {
                        throw new BadRequestException("Tenant name already in use");
                    }
                });

        tenant.setName(request.getName());
        tenant.setActive(request.isActive());

        Tenant updatedTenant = tenantRepository.save(tenant);

        return new TenantResponse(
                updatedTenant.getId(),
                updatedTenant.getName(),
                updatedTenant.isActive()
        );
    }
    
    @Override
    public List<TenantUserResponse> getTenantUsers(Long tenantId) {

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));

        List<User> users = userRepository.findByTenant(tenant);

        return users.stream()
                .map(user -> new TenantUserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.isActive()
                ))
                .collect(Collectors.toList());
    }
    
    
}

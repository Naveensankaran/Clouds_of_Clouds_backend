package com.coc.cloudstorage.service;

import java.util.List;

import com.coc.cloudstorage.dto.CreateTenantRequest;
import com.coc.cloudstorage.dto.TenantResponse;
import com.coc.cloudstorage.dto.TenantUserResponse;
import com.coc.cloudstorage.dto.UpdateTenantRequest;

public interface TenantService {

    TenantResponse createTenant(CreateTenantRequest request);
    TenantResponse getTenantById(Long tenantId);
    TenantResponse updateTenant(Long tenantId, UpdateTenantRequest request);
    List<TenantUserResponse> getTenantUsers(Long tenantId);
}

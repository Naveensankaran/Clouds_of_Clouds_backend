package com.coc.cloudstorage.serviceImpl;

import com.coc.cloudstorage.service.PermissionService;
import com.coc.cloudstorage.util.Permission;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Override
    public List<String> getAllPermissions() {
        return Arrays.stream(Permission.values())
                .map(Enum::name)
                .collect(Collectors.toList());
    }
}

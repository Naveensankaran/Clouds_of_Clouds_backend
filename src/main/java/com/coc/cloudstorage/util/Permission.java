package com.coc.cloudstorage.util;

public enum Permission {

    USER_CREATE,
    USER_READ,
    USER_UPDATE,
    USER_DELETE,

    ROLE_CREATE,
    ROLE_READ,
    ROLE_ASSIGN,

    FILE_UPLOAD,
    FILE_DOWNLOAD,
    FILE_DELETE,
    FILE_SHARE,

    TENANT_CREATE,
    TENANT_READ,
    TENANT_UPDATE,

    AUDIT_READ,
    CONFIG_UPDATE
}

package com.coc.cloudstorage.util;

import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordUtil {

    private PasswordUtil() {}

    public static String hash(String rawPassword, PasswordEncoder encoder) {
        return encoder.encode(rawPassword);
    }
}

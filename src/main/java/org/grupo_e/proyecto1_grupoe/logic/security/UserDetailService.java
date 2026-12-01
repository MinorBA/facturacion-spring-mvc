package org.grupo_e.proyecto1_grupoe.logic.security;

import org.springframework.security.core.userdetails.User;

public interface UserDetailService {
    User loadUserByUsername(String username);
}
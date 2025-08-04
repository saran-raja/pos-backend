package com.pos.pos.service;

import com.pos.pos.dto.UserCreateRequestDTO;
import com.pos.pos.dto.UserResponseDTO;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface UserDetailsService {
    UserDetails loadUserByUsername(String email) throws UsernameNotFoundException;
//    UserResponseDTO createUser(UserCreateRequestDTO request);

}

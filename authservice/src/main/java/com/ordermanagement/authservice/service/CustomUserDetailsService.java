package com.ordermanagement.authservice.service;

import com.ordermanagement.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;


    /**
     * @param username
     * @return
     * @throws UsernameNotFoundException
     *
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         com.ordermanagement.authservice.entity.User user =userRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("User Details not found: "+username));

        List<GrantedAuthority> authorities= List.of(new SimpleGrantedAuthority(user.getRole()));
        return new User(user.getEmail(),user.getPassword(),authorities);
    }
}

package com.example.demo.service;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.mapper.UserMapper;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
   private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    
    public CustomUserDetailsService(UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }
    
    
    // @Override
    // public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    //     // 这里应该从数据库加载用户信息
    //     // 示例中使用硬编码的用户
        
    //     if ("admin".equals(username)) {
    //         return User.builder()
    //             .username("admin")
    //             .password(passwordEncoder.encode("admin123"))
    //             .authorities("ROLE_ADMIN")
    //             .build();
    //     } else if ("user".equals(username)) {
    //         return User.builder()
    //             .username("user")
    //             .password(passwordEncoder.encode("user123"))
    //             .authorities("ROLE_USER")
    //             .build();
    //     } else {
    //         throw new UsernameNotFoundException("User not found: " + username);
    //     }
    // }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.example.demo.entities.User user = userMapper.findByUsername(username);
        
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        
        return org.springframework.security.core.userdetails.User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            // .authorities(user.getAuthorities())
            .authorities("ROLE_USER")
            .build();
    }
    
    // 注册新用户
    public com.example.demo.entities.User registerUser(String username, String password, String email, String role) {
        com.example.demo.entities.User newUser = new com.example.demo.entities.User();
        newUser.setUsername(username);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setEmail(email);
        newUser.setRole(role);
        
        userMapper.insert(newUser);
        return newUser;
    }
    
}
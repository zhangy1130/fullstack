package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/api/public/**", "/login", "/css/**", "/js/**", "/images/**").permitAll()
                .requestMatchers("/api/categories").permitAll()  // 允许访问分类接口
                .requestMatchers("/api/orders").permitAll()     // 允许创建订单
                .anyRequest().authenticated()
            )
            .formLogin(
                form -> form
                // .loginPage("/login")           // 自定义登录页面URL
                // .loginProcessingUrl("/perform_login")  // 处理登录的URL
                .defaultSuccessUrl("/", true)      // 登录成功后跳转的URL
                // .failureUrl("/login?error=true")       // 登录失败后跳转的URL
                // .usernameParameter("username")         // 用户名参数名
                // .passwordParameter("password")         // 密码参数名
                .permitAll()
            )
            .logout(
                logout -> logout
            //     .logoutUrl("/perform_logout")          // 登出URL
                .logoutSuccessUrl("/login?logout=true") // 登出成功后跳转的URL
                .permitAll()
            )
            // .csrf(csrf -> csrf.disable());  // 开发阶段可以禁用CSRF，生产环境建议启用
            ;
        return http.build();
    }
}
package com.example.demo.config;

import com.example.demo.model.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((auth) -> auth
                        // publicas
                        .requestMatchers("/", "/login").permitAll()
                        // privadas
                        .requestMatchers(HttpMethod.OPTIONS, "/home").hasAnyRole(Role.USER.name(), Role.ADMIN.name(), Role.DOCTOR.name())
                        // doctores
                        .requestMatchers("/fichas/**").hasAnyRole(Role.ADMIN.name(), Role.DOCTOR.name())
                        // usuarios
                        .requestMatchers("/citas/**").hasAnyRole(Role.USER.name(), Role.ADMIN.name(), Role.DOCTOR.name())
                        .requestMatchers("/**.css").permitAll()
                        .anyRequest().authenticated()
                );

        http.formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/home", true)
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );


        return http.build();
    }


    @Bean
     public UserDetailsService users() {
        // The builder will ensure the passwords are encoded before saving in memory
        //
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode("password"))
                .roles(Role.USER.name())
                .build();
        UserDetails doctor = User.builder()
                .username("doctor")
                .password(passwordEncoder().encode("password"))
                .roles(Role.DOCTOR.name())
                .build();
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("password"))
                .roles(Role.ADMIN.name())
                .build();
        return new InMemoryUserDetailsManager(user, doctor, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
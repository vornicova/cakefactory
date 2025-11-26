package com.example.cakefactory.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // для REST проще отключить CSRF на старте
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // наш API и H2-консоль доступны без авторизации
                        .requestMatchers("/api/**", "/h2-console/**").permitAll()
                        // всё остальное тоже пока пускаем
                        .anyRequest().permitAll()
                )
                // нужно, чтобы H2-консоль открывалась в iframe
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }
}

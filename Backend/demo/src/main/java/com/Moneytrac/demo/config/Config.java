package com.Moneytrac.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.HttpSecurityDsl;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class Config {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(Customizer ->Customizer.disable());
//        http.authorizeHttpRequests(request-> request.anyRequest().authenticated());
        http.formLogin(form->form.disable());
        http.httpBasic(form->form.disable());
//        http.sessionManagement(session->session.sessionCreationPolicy(Sess))
        return http.build();
    }
}

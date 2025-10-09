package com.example.feemanagementsystem.config;

import com.example.feemanagementsystem.jwt.JwtAuthFilter;
import com.example.feemanagementsystem.jwt.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtAuthFilter jwtAuthFilter;
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
    return configuration.getAuthenticationManager();
    }


    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return   http
                  .csrf(csrf->csrf.disable())
                  .authorizeHttpRequests(auth->auth
                          .requestMatchers(
                        		
                        		 // your login page URL
                        		
                        		  "/mainLogin",
                        		  "/forgot-password",
                        		    "/auth/**", 
                        		    "/WEB-INF/jsp/**",
                        		    "/resources/**",
                        		    "/password-controller/**",
                        		    "/showVerifyEmail",
                        		    "/otp-controller/**",
                                  "/v3/api-docs/**",
                                  "/swagger-ui/**",
                                  "/swagger-ui.html",
                                  "/swagger-resources/**",
                                  "/webjars/**",
                                  "/favicon.ico"
                          ).permitAll()
                          .requestMatchers("/admin/getFeeStructure").hasAnyAuthority("ROLE_ADMIN","ROLE_TEACHER")
                          .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
                          //.requestMatchers("/teacher/getById/**").hasAnyAuthority("ROLE_ADMIN","ROLE_TEACHER")
                          .requestMatchers("/teacher/**").hasAuthority("ROLE_ADMIN")
                          .requestMatchers("/student/**").hasAnyAuthority("ROLE_ADMIN","ROLE_TEACHER")
                                  .anyRequest().authenticated())
                     .sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                  .authenticationProvider(authenticationProvider())
                  .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class).build();
    }
}

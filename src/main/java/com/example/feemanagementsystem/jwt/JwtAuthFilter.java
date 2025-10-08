package com.example.feemanagementsystem.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    
//    // Define URLs to exclude from JWT filter
//    private static final List<String> EXCLUDED_URLS = List.of(
//    	    "/mainLogin",
//    	    "/auth/",
//    	    "/v3/api-docs/",
//    	    "/swagger-ui/",
//    	    "/swagger-ui.html",
//    	    "/swagger-resources/"
//    	);

    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    	
       
//    	 String path = request.getServletPath();
//
//    	    boolean isExcluded = EXCLUDED_URLS.stream().anyMatch(path::startsWith);
//    	    if (isExcluded) {
//    	        filterChain.doFilter(request, response);
//    	        return; // Skip JWT validation for these URLs
//    	    }
     String authHeader=request.getHeader("Authorization");
     String token=null;
     String username=null;

     if(authHeader!=null && authHeader.startsWith("Bearer ")){
         token=authHeader.substring(7);
         try {
             username = jwtUtil.extractUsernameFromToken(token);
         }
         catch (Exception e){

             System.out.println("Jwt extraction failed "+e.getMessage());
         }
     }

     if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
     UserDetails UserDetail= customUserDetailsService.loadUserByUsername(username);
        String roleTokens= jwtUtil.extractRoleFromToken(token);
         if (jwtUtil.validateToken(token,UserDetail.getUsername(),roleTokens)){
             UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(UserDetail,null,UserDetail.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
         }
     }
filterChain.doFilter(request,response);
    }
}

package com.www.ihub.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.www.ihub.service.CustomerService;
import com.www.ihub.token.CustomerToken;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomerFilter extends OncePerRequestFilter {

	
	@Autowired
	private CustomerToken customerToken;
	
	@Autowired
	private CustomerService customerService;

	@Override
	protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain filterChain)
	        throws ServletException, IOException {

	    try {
	        
	        String header = req.getHeader("Authorization");

	        if (header != null && header.startsWith("Bearer ")) {

	            String token = header.substring(7);
	            System.out.println("Token: " + token);

	            String username = customerToken.extractUserName(token);

	            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

	                UserDetails userDetails = customerService.loadUserByUsername(username);

	                if (customerToken.validateToken(userDetails, token)) {

	                    UsernamePasswordAuthenticationToken auth =
	                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

	                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));

	                    SecurityContextHolder.getContext().setAuthentication(auth);
	                }
	            }
	        }
	    } catch (Exception e) {
	        System.out.println("JWT Error: " + e.getMessage());
	    }

	    filterChain.doFilter(req, res);
	}

}

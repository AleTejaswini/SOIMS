package com.soims.SOIMS.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization");

		if (header == null || !header.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		try {

			String token = header.substring(7);

			Claims claims = Jwts.parserBuilder().setSigningKey(jwtUtil.getSigningKey()).build().parseClaimsJws(token)
					.getBody();

			String username = claims.getSubject();
			String role = claims.get("role", String.class);

			SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role);

			UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null,
					List.of(authority));

			SecurityContextHolder.getContext().setAuthentication(authentication);

		} catch (Exception e) {

			SecurityContextHolder.clearContext();
		}

		filterChain.doFilter(request, response);
	}
}

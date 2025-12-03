package com.server.cab.jwt;

import com.server.cab.model.Rolemodel;
import com.server.cab.model.Routemodel;
import com.server.cab.model.Usermodel;
import com.server.cab.repo.Rolerepo;
import com.server.cab.repo.Userrepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    Userrepo userrepo;
    @Autowired
    Rolerepo rolerepo;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. Read Authorization header
        String authHeader = request.getHeader("Authorization");

        String token = null;
        String username = null;

        // 2. Extract token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7); // remove "Bearer "
            username = jwtUtils.extractUsername(token); // your method
        }

        // 3. Validate token and set Security Context
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            Usermodel user = userrepo.findByFullName(username).orElse(null);
            String orgIdParam = request.getParameter("orgId");
            Long orgId = (orgIdParam != null) ? Long.parseLong(orgIdParam) : null;
            Optional<Rolemodel> role = rolerepo.findByUserIdAndOrgId(user.getId(), orgId);
            if (role.isEmpty()) {
                throw new RuntimeException("User does not belong to this org");
            }
            user.setRole(role.get().getRoleName());

            if (jwtUtils.validateToken(token, user)) {

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                user.getAuthorities()
                        );

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);

    }
}

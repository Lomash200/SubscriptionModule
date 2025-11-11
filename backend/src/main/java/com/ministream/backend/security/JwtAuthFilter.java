package com.ministream.backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Yeh bhi ek component hai
public class JwtAuthFilter extends OncePerRequestFilter { // Yeh har request par ek baar chalta hai

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService; // Yeh hamara UserDetailsServiceImpl hai

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Header se 'Authorization' nikaalo
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // 2. Check karo ki header hai, aur 'Bearer ' se start hota hai ya nahi
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response); // Agar nahi, toh request ko aage badha do
            return;
        }

        // 3. Token ko 'Bearer ' prefix se alag karo
        jwt = authHeader.substring(7); // "Bearer " ke baad (7th character se)

        try {
            // 4. Token se email (username) nikaalo
            userEmail = jwtUtil.getUsernameFromToken(jwt);

            // 5. Check karo ki user already logged-in (authenticated) toh nahi hai
            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // 6. Email se UserDetails load karo (DB se)
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

                // 7. Token ko validate karo
                if (jwtUtil.validateToken(jwt, userDetails)) {

                    // 8. Agar token valid hai, toh Spring Security context set karo
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null, // Credentials null rakhte hain kyunki token hai
                            userDetails.getAuthorities()
                    );
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // Context mein set kar diya, ab Spring ko pata hai yeh user logged-in hai
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            // Agar token invalid hai (expire ho gaya, signature galat hai) toh error aayega
            // Hum yahaan log kar sakte hain, par request ko aage badha denge
            // (context set nahi hoga, toh user "unauthorized" hi rahega)
            logger.warn("JWT token validation failed: " + e.getMessage());
        }

        // 9. Request ko aage badha do (agle filter ya controller ke paas)
        filterChain.doFilter(request, response);
    }
}
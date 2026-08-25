package com.nitch_corp.paiya.shared.securite.securiteconfig.configSecurity;

import com.nitch_corp.paiya.shared.securite.securiteconfig.UserDetailsconf.UserServicesSecure;
import com.nitch_corp.paiya.shared.securite.securiteconfig.jwt.AuthEntryPointJwt;
import com.nitch_corp.paiya.shared.securite.securiteconfig.jwt.AuthTokenFilter;
import com.nitch_corp.paiya.shared.utils.constantSecurities.JavaConstant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)  // Optionnel si tu n'utilises plus @PreAuthorize, tu peux le retirer
public class SecurityConfig {

    private final AuthEntryPointJwt unauthorizedHandler;
    private final AuthTokenFilter authenticationFilter;
    private final UserServicesSecure userServicesSecure;

    public SecurityConfig(AuthEntryPointJwt unauthorizedHandler,
                          AuthTokenFilter authenticationFilter,
                          @Lazy UserServicesSecure userServicesSecure) {
        this.unauthorizedHandler = unauthorizedHandler;
        this.authenticationFilter = authenticationFilter;
        this.userServicesSecure = userServicesSecure;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(JavaConstant.PUBLIC_URLS).permitAll()
                        .requestMatchers(JavaConstant.TITAN_ADMIN_URLS).hasRole("TITAN_ADMIN")
                        .requestMatchers(JavaConstant.ADMIN_EVENT_URLS).hasAnyRole("ADMIN_EVENT", "TITAN_ADMIN")
                        .requestMatchers(JavaConstant.AUTHENTICATED_URLS).hasAnyRole("USER", "ADMIN_EVENT", "TITAN_ADMIN")
                        .anyRequest().authenticated()
                );

        http.authenticationProvider(authenticationProvider());
        http.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // Les autres beans restent inchangés (passwordEncoder, authenticationProvider, authenticationManager, corsConfigurationSource)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userServicesSecure);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // Configuration CORS spécifique pour production et développement
        configuration.setAllowedOriginPatterns(Arrays.asList(
            "http://localhost:*", 
            "http://161.97.110.189:*",
            "https://astonishing-medovik-c97d49.netlify.app",
            "https://*.netlify.app",
            "https://titan-backend-springboot-new-*.onrender.com"
        ));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setExposedHeaders(Arrays.asList("x-auth-token", "authorization", "content-type"));
        configuration.setAllowCredentials(true);
        configuration.setMaxAge(3600L); // Cache preflight pour 1 heure
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
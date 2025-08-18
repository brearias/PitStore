package com.pitstoredw.config;

import com.pitstoredw.service.impl.UsuarioDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UsuarioDetailsService userDetailsService;

    public SecurityConfig(UsuarioDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authProvider(PasswordEncoder pe) {
        DaoAuthenticationProvider p = new DaoAuthenticationProvider();
        p.setUserDetailsService(userDetailsService);
        p.setPasswordEncoder(pe);
        return p;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration cfg) throws Exception {
        return cfg.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, DaoAuthenticationProvider ap) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authenticationProvider(ap)
            .authorizeHttpRequests(reg -> reg
                .requestMatchers("/", "/index",
                                 "/productos/**", "/resenas/**",
                                 "/carrito", "/checkout", "/confirmacion/**",
                                 "/api/auth/**", "/api/pedidos",
                                 "/css/**", "/js/**", "/img/**", "/webjars/**").permitAll()
                .anyRequest().permitAll()
            )
            .formLogin(login -> login
                .loginPage("/")               // usamos el modal en /
                .loginProcessingUrl("/login") // acción del form
                .defaultSuccessUrl("/", true) // volver al home
                .permitAll()
            )
            .logout(l -> l
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .permitAll()
            );
        return http.build();
    }
}

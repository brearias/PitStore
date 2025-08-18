package com.pitstoredw.service.impl;

import com.pitstoredw.dao.UsuarioDao;
import com.pitstoredw.domain.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioDao usuarioDao;

    public UsuarioDetailsService(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario u = usuarioDao.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("No existe usuario: " + email));

        return User.withUsername(u.getEmail())
                .password(u.getPasswordHash())
                .authorities("ROLE_USER")
             
                .build();
    }
}
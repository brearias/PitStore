package com.pitstoredw.service.impl;

import com.pitstoredw.dao.RolDao;
import com.pitstoredw.dao.UsuarioDao;
import com.pitstoredw.domain.Rol;
import com.pitstoredw.domain.Usuario;
import com.pitstoredw.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Set;

@Service
public class UsuarioServiceImpl implements UsuarioService {

  private final UsuarioDao usuarioDao;
  private final RolDao rolDao;
  private final PasswordEncoder encoder;

  public UsuarioServiceImpl(UsuarioDao u, RolDao r, PasswordEncoder e) {
    this.usuarioDao = u; this.rolDao = r; this.encoder = e;
  }

  @Override
  @Transactional
  public Usuario registrar(String nombre, String email, String rawPassword) {
    usuarioDao.findByEmail(email).ifPresent(u -> {
      throw new IllegalArgumentException("El correo ya está registrado");
    });

    Rol rolUser = rolDao.findByNombre("ROLE_USER")
      .orElseGet(() -> {
        Rol nuevo = new Rol();
        nuevo.setNombre("ROLE_USER");
        return rolDao.save(nuevo);
      });

    Usuario u = new Usuario();
    u.setNombre(nombre);
    u.setEmail(email);
    u.setPasswordHash(encoder.encode(rawPassword));
    u.setEnabled(true);
    u.setRoles(Set.of(rolUser));
    return usuarioDao.save(u);
  }
}

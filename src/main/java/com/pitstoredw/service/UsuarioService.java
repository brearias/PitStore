package com.pitstoredw.service;

import com.pitstoredw.domain.Usuario;

public interface UsuarioService {
  Usuario registrar(String nombre, String email, String rawPassword);
}

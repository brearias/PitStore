package com.pitstoredw.controller;

import com.pitstoredw.dao.UsuarioDao;
import com.pitstoredw.domain.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@Component
public class GlobalModel {

  private final UsuarioDao usuarioDao;

  public GlobalModel(UsuarioDao usuarioDao) {
    this.usuarioDao = usuarioDao;
  }

  
  @ModelAttribute("currentUserName")
  public String currentUserName() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
      return null;
    }
    String email = auth.getName(); 
    return usuarioDao.findByEmail(email)
        .map(Usuario::getNombre)     
        .orElse(email);           
  }
}

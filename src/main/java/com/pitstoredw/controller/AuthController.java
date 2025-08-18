package com.pitstoredw.controller;

import com.pitstoredw.service.UsuarioService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UsuarioService usuarioService;
  public AuthController(UsuarioService usuarioService) { this.usuarioService = usuarioService; }

  @PostMapping("/registro")
  public ResponseEntity<?> registro(@RequestParam String nombre,
                                    @RequestParam String email,
                                    @RequestParam String password) {
    try {
      usuarioService.registrar(nombre, email, password);
      return ResponseEntity.ok().build();
    } catch (IllegalArgumentException ex) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }
  }
}

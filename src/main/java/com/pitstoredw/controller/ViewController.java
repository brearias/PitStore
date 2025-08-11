package com.pitstoredw.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

  @GetMapping({"/", "/index"})
  public String home() { return "index"; }

  @GetMapping("/productos")
  public String productos() { return "productos/listado"; 
  }

  @GetMapping("/carrito")
  public String carrito() { return "carrito/ver"; }

  @GetMapping("/checkout")
  public String checkout() { return "checkout"; }

  @GetMapping("/resenas")
  public String resenas() { return "resenas/listado"; }
  
  
}

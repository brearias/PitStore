package com.pitstoredw.controller;

import com.pitstoredw.dao.PedidoDao;
import com.pitstoredw.domain.Pedido;
import com.pitstoredw.domain.TipoEntrega;
import com.pitstoredw.dto.CheckoutDTO;
import com.pitstoredw.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@Controller
public class CheckoutController {

  private final PedidoService pedidoService;
  private final PedidoDao pedidoDao;

  public CheckoutController(PedidoService pedidoService, PedidoDao pedidoDao) {
    this.pedidoService = pedidoService;
    this.pedidoDao = pedidoDao;
  }

  @GetMapping("/checkout")
  public String checkout() {
    return "checkout";
  }

  @PostMapping("/api/pedidos")
  @ResponseBody
  public ResponseEntity<?> crearPedido(@RequestBody CheckoutDTO req, Authentication auth) {
    var items = req.items.stream()
        .map(i -> new PedidoService.ItemCarritoDTO(i.productoId, i.cantidad, i.precio))
        .collect(Collectors.toList());

    String email = (auth != null ? auth.getName() : null);

    Pedido p = pedidoService.crearPedido(
        items,
        TipoEntrega.valueOf(req.tipoEntrega),
        req.direccion,
        req.nombre,
        req.telefono,
        email
    );
    return ResponseEntity.ok(p.getId());
  }

  @GetMapping("/confirmacion/{id}")
  public String confirmar(@PathVariable Long id, Model model) {
    Pedido p = pedidoDao.findById(id).orElseThrow();
    model.addAttribute("pedido", p);
    return "confirmacion";
  }
}

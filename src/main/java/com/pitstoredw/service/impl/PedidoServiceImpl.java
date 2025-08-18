package com.pitstoredw.service.impl;

import com.pitstoredw.dao.PedidoDao;
import com.pitstoredw.dao.ProductoDao;
import com.pitstoredw.dao.UsuarioDao;
import com.pitstoredw.domain.*;
import com.pitstoredw.service.PedidoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

  private final PedidoDao pedidoDao;
  private final ProductoDao productoDao;
  private final UsuarioDao usuarioDao;

  public PedidoServiceImpl(PedidoDao pedidoDao, ProductoDao productoDao, UsuarioDao usuarioDao) {
    this.pedidoDao = pedidoDao;
    this.productoDao = productoDao;
    this.usuarioDao = usuarioDao;
  }

  @Override
  @Transactional
  public Pedido crearPedido(List<ItemCarritoDTO> items,
                            TipoEntrega tipoEntrega, String direccionEntrega,
                            String nombreCliente, String telefonoCliente,
                            String emailUsuarioAutenticado) {

    if (items == null || items.isEmpty())
      throw new IllegalArgumentException("El carrito está vacío");

    if (tipoEntrega == null)
      throw new IllegalArgumentException("Tipo de entrega requerido");

    if (tipoEntrega == TipoEntrega.DOMICILIO &&
        (direccionEntrega == null || direccionEntrega.isBlank()))
      throw new IllegalArgumentException("La dirección es requerida para entrega a domicilio");

    Pedido pedido = new Pedido();
    pedido.setFecha(LocalDateTime.now());
    pedido.setTipoEntrega(tipoEntrega);
    pedido.setDireccionEntrega(tipoEntrega == TipoEntrega.DOMICILIO ? direccionEntrega : null);

    // Usuario autenticado (opcional)
    if (emailUsuarioAutenticado != null && !emailUsuarioAutenticado.isBlank()) {
      usuarioDao.findByEmail(emailUsuarioAutenticado).ifPresent(pedido::setUsuario);
    } else {
      // Invitado
      pedido.setNombreCliente(nombreCliente);
      pedido.setTelefonoCliente(telefonoCliente);
    }

    long total = 0L;
    for (ItemCarritoDTO it : items) {
      Producto prod = productoDao.findById(it.productoId())
          .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + it.productoId()));
      PedidoItem pi = new PedidoItem();
      pi.setProducto(prod);
      pi.setCantidad(it.cantidad() == null ? 1 : it.cantidad());
      pi.setPrecioUnitario(prod.getPrecio()); // precio de catálogo
      pedido.addItem(pi);
      total += pi.getSubtotal();
    }

    // Delivery
    if (tipoEntrega == TipoEntrega.DOMICILIO) total += 3000L;

    pedido.setTotal(total);
    return pedidoDao.save(pedido);
  }
}

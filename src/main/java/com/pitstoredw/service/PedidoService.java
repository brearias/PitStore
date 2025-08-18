package com.pitstoredw.service;

import com.pitstoredw.domain.Pedido;
import com.pitstoredw.domain.TipoEntrega;
import java.util.List;

public interface PedidoService {
  static record ItemCarritoDTO(Long productoId, Integer cantidad, Long precio) {}
  Pedido crearPedido(List<ItemCarritoDTO> items,
                     TipoEntrega tipoEntrega, String direccionEntrega,
                     String nombreCliente, String telefonoCliente,
                     String emailUsuarioAutenticado // puede ser null (invitado)
  );
}

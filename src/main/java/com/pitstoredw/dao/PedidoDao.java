package com.pitstoredw.dao;

import com.pitstoredw.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoDao extends JpaRepository<Pedido, Long> {}

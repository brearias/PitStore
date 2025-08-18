package com.pitstoredw.dao;

import com.pitstoredw.domain.PedidoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoItemDao extends JpaRepository<PedidoItem, Long> {
}

package com.pitstoredw.dao;

import com.pitstoredw.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoDao extends JpaRepository<Producto, Long> {
  List<Producto> findByCategoria_Slug(String slug);
}

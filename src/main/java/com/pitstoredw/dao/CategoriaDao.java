package com.pitstoredw.dao;

import com.pitstoredw.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoriaDao extends JpaRepository<Categoria, Long> {
  Optional<Categoria> findBySlug(String slug);
}

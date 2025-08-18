package com.pitstoredw.config;

import com.pitstoredw.dao.CategoriaDao;
import com.pitstoredw.dao.ProductoDao;
import com.pitstoredw.domain.Categoria;
import com.pitstoredw.domain.Producto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {
  private final CategoriaDao catDao;
  private final ProductoDao prodDao;

  public DataSeeder(CategoriaDao c, ProductoDao p){ this.catDao=c; this.prodDao=p; }

  @Override public void run(String... args) {
    if (prodDao.count() > 0) return;

    Categoria exteriores = saveCat("Exteriores","exteriores");
    Categoria emblemas = saveCat("Emblemas","emblemas");
    Categoria iluminacion = saveCat("Iluminación","iluminacion");
    Categoria accesorios = saveCat("Accesorios","accesorios");

    prodDao.saveAll(List.of(
      crear("Bota aguas Honda Civic (8va gen)", 35000L, "/img/productos/bota.png", exteriores),
      crear("Bota aguas Mitsubishi Lancer 2008", 35000L, "/img/productos/botam.png", exteriores),
      crear("Emblemas BMW (color)", 20000L, "/img/productos/emblema.png", emblemas),
      crear("Emblemas BMW (blanco y negro)", 12000L, "/img/productos/embleman.png", emblemas),
      crear("Halógenos Toyota Yaris", 40000L, "/img/productos/halo.png", iluminacion),
      crear("Tornillos de color", 5000L, "/img/productos/tornillos.jpg", accesorios)
    ));
  }

  private Categoria saveCat(String nombre, String slug){
    return catDao.findBySlug(slug).orElseGet(() -> {
      Categoria c = new Categoria();
      c.setNombre(nombre); c.setSlug(slug);
      return catDao.save(c);
    });
  }
  private Producto crear(String nombre, Long precio, String imagen, Categoria cat){
    Producto p = new Producto();
    p.setNombre(nombre); p.setPrecio(precio); p.setImagen(imagen);
    p.setCategoria(cat); p.setDescripcion("");
    return p;
  }
}

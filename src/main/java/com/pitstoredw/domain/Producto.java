package com.pitstoredw.domain;

import jakarta.persistence.*;

@Entity @Table(name="productos")
public class Producto {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false) private String nombre;
  @Column(nullable=false) private Long precio; // colones
  private String imagen;
  @Column(length=2000) private String descripcion;

  @ManyToOne(optional=false) private Categoria categoria;

 
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public Long getPrecio() { return precio; }
  public void setPrecio(Long precio) { this.precio = precio; }
  public String getImagen() { return imagen; }
  public void setImagen(String imagen) { this.imagen = imagen; }
  public String getDescripcion() { return descripcion; }
  public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
  public Categoria getCategoria() { return categoria; }
  public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}

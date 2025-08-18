package com.pitstoredw.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "pedido_items")
public class PedidoItem {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "pedido_id")
  private Pedido pedido;

  @ManyToOne(optional = false)
  @JoinColumn(name = "producto_id")
  private Producto producto;

  private Integer cantidad;
  private Long precioUnitario;

  @Transient
  public Long getSubtotal() {
    long p = (precioUnitario == null ? 0 : precioUnitario);
    int c = (cantidad == null ? 0 : cantidad);
    return p * c;
  }

  // Getters/Setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Pedido getPedido() { return pedido; }
  public void setPedido(Pedido pedido) { this.pedido = pedido; }

  public Producto getProducto() { return producto; }
  public void setProducto(Producto producto) { this.producto = producto; }

  public Integer getCantidad() { return cantidad; }
  public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

  public Long getPrecioUnitario() { return precioUnitario; }
  public void setPrecioUnitario(Long precioUnitario) { this.precioUnitario = precioUnitario; }
}

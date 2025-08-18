package com.pitstoredw.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = true) // invitado = null
  @JoinColumn(name = "usuario_id", nullable = true)
  private Usuario usuario;

  private LocalDateTime fecha;

  @Enumerated(EnumType.STRING)
  private TipoEntrega tipoEntrega;

  @Column(length = 1000)
  private String direccionEntrega;


  private String nombreCliente;
  private String telefonoCliente;

  private Long total;

  @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<PedidoItem> items = new ArrayList<>();

  public void addItem(PedidoItem it) {
    this.items.add(it);
    it.setPedido(this);
  }


  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Usuario getUsuario() { return usuario; }
  public void setUsuario(Usuario usuario) { this.usuario = usuario; }

  public LocalDateTime getFecha() { return fecha; }
  public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

  public TipoEntrega getTipoEntrega() { return tipoEntrega; }
  public void setTipoEntrega(TipoEntrega tipoEntrega) { this.tipoEntrega = tipoEntrega; }

  public String getDireccionEntrega() { return direccionEntrega; }
  public void setDireccionEntrega(String direccionEntrega) { this.direccionEntrega = direccionEntrega; }

  public String getNombreCliente() { return nombreCliente; }
  public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

  public String getTelefonoCliente() { return telefonoCliente; }
  public void setTelefonoCliente(String telefonoCliente) { this.telefonoCliente = telefonoCliente; }

  public Long getTotal() { return total; }
  public void setTotal(Long total) { this.total = total; }

  public List<PedidoItem> getItems() { return items; }
  public void setItems(List<PedidoItem> items) { this.items = items; }
}

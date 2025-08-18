package com.pitstoredw.domain;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name="usuarios", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class Usuario {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;

  private String nombre;

  @Column(nullable=false) private String email;
  @Column(nullable=false) private String passwordHash;

  private boolean enabled = true;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(name="usuario_roles",
      joinColumns=@JoinColumn(name="usuario_id"),
      inverseJoinColumns=@JoinColumn(name="rol_id"))
  private Set<Rol> roles;


  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPasswordHash() { return passwordHash; }
  public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
  public boolean isEnabled() { return enabled; }
  public void setEnabled(boolean enabled) { this.enabled = enabled; }
  public Set<Rol> getRoles() { return roles; }
  public void setRoles(Set<Rol> roles) { this.roles = roles; }
}

package com.pitstoredw.dto;

import java.util.List;

public class CheckoutDTO {
  public static class Item {
    public Long productoId;
    public Integer cantidad;
    public Long precio; 
  }
  public List<Item> items;
  public String tipoEntrega;  
  public String direccion;   
  public String nombre;       
  public String telefono;    
}

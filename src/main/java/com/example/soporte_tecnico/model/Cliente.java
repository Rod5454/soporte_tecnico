//Marco suarez

package com.example.soporte_tecnico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity 
@Table(name = "clientes") 
public class Cliente {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
        
    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String nombre;
    
    @NotBlank(message = "El email del cliente es obligatorio")
    private String email;

    public Cliente() {}

    public Long getId() { return id; }  
    public void setId(Long id) { this.id = id; }    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

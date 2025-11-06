//Marco suarez

package com.example.soporte_tecnico.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "solicitudes")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
    
    @NotBlank(message = "El título del problema es obligatorio")
    @Size(min = 5, max = 150, message = "El título debe tener entre 5 y 150 caracteres")
    private String titulo;
    
    @NotBlank(message = "La descripción del problema es obligatoria")
    @Column(columnDefinition = "TEXT")                                                                                             
    private String descripcion;
    
    private String estado; 

    @Min(value = 1, message = "La prioridad debe ser al menos 1")
    @NotNull(message = "La prioridad es obligatoria")
    private Integer prioridad;
    
    @ManyToOne(fetch = FetchType.EAGER) 
    @JoinColumn(name = "cliente_id", nullable = false) 
    @NotNull(message = "Los datos del cliente son obligatorios")
    
    private Cliente cliente; 

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "tecnico_id", nullable = true) 
    private Tecnico tecnico;
    

    public Solicitud() {
        this.estado = "Pendiente"; 
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Integer getPrioridad() { return prioridad; }
    public void setPrioridad(Integer prioridad) { this.prioridad = prioridad; }
    public Tecnico getTecnico() { return tecnico; }
    public void setTecnico(Tecnico tecnico) { this.tecnico = tecnico; }
}

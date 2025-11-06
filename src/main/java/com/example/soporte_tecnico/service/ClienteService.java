package com.example.soporte_tecnico.service;


import com.example.soporte_tecnico.model.Cliente;
import java.util.List;

public interface ClienteService {
    Cliente guardar(Cliente cliente);
    List<Cliente> buscarTodos();
}
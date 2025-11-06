package com.example.soporte_tecnico.service;

import com.example.soporte_tecnico.model.Tecnico;
import java.util.List;
import java.util.Optional;

public interface TecnicoService {
    Tecnico guardar(Tecnico tecnico);
    List<Tecnico> buscarTodos();
    Optional<Tecnico> buscarPorId(Long id);
}
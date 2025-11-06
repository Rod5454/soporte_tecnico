package com.example.soporte_tecnico.service;


import com.example.soporte_tecnico.model.Tecnico;
import com.example.soporte_tecnico.repository.TecnicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TecnicoServiceImpl implements TecnicoService {

    private final TecnicoRepository tecnicoRepository;

    public TecnicoServiceImpl(TecnicoRepository tecnicoRepository) {
        this.tecnicoRepository = tecnicoRepository;
    }

    @Override
    public Tecnico guardar(Tecnico tecnico) {
        return tecnicoRepository.save(tecnico);
    }

    @Override
    public List<Tecnico> buscarTodos() {
        return tecnicoRepository.findAll();
    }
    
    @Override
    public Optional<Tecnico> buscarPorId(Long id) {
        return tecnicoRepository.findById(id);
    }
}
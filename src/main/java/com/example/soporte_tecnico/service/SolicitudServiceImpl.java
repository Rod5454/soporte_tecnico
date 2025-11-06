//Rodolfo Gonzales


package com.example.soporte_tecnico.service;


import com.example.soporte_tecnico.exception.SolicitudNotFoundException;
import com.example.soporte_tecnico.model.Solicitud;
import com.example.soporte_tecnico.repository.SolicitudRepository; 
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    private final SolicitudRepository solicitudRepository; 

    public SolicitudServiceImpl(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }


    @Override
    public Solicitud guardar(Solicitud solicitud) {
        return solicitudRepository.save(solicitud);
    }

    @Override
    public List<Solicitud> buscarTodas() {
        return solicitudRepository.findAll();
    }

    @Override
    public Optional<Solicitud> buscarPorId(Long id) {
        return solicitudRepository.findById(id);
    }

    @Override
    public Solicitud actualizar(Long id, Solicitud solicitudActualizada) {
        if (!solicitudRepository.existsById(id)) {
            throw new SolicitudNotFoundException("Solicitud con ID " + id + " no encontrada para actualizar.");
        }
        
        solicitudActualizada.setId(id);
        return solicitudRepository.save(solicitudActualizada);
    }

    @Override
    public void eliminar(Long id) {
        if (!solicitudRepository.existsById(id)) {
            throw new SolicitudNotFoundException("Solicitud con ID " + id + " no encontrada para eliminar.");
        }
        solicitudRepository.deleteById(id);
    }
    

    
    
    @Override
    public List<Solicitud> buscarPendientes() {
        return solicitudRepository.findByEstado("Pendiente");
    }
    
}
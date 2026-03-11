package com.ordenesservice.ordenesservice.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ordenesservice.ordenesservice.model.Orden;

@Service
public class OrdenService {
    
    private final List<Orden> ordenes = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Orden createOrden(Orden orden) {
        orden.setId(counter.getAndIncrement());
        orden.setFecha(LocalDateTime.now());
        orden.setStatus("PENDIENTE");
        ordenes.add(orden);
        return orden;
    }

    public List<Orden> getAllOrdenes() {
        return new ArrayList<>(ordenes);
    }

    public List<Orden> getOrdenesByUsuarioId(Long usuarioId) {
        return ordenes.stream()
                .filter(o -> o.getUsuarioId().equals(usuarioId))
                .collect(Collectors.toList());
    }

    public Optional<Orden> updateStatus(Long id, String status) {
        return ordenes.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .map(orden -> {
                    orden.setStatus(status);
                    return orden;
                });
    }
}

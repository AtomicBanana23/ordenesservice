package com.ordenesservice.ordenesservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordenesservice.ordenesservice.model.Orden;
import com.ordenesservice.ordenesservice.service.OrdenService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
@Log4j2
public class OrdenController {

    private final OrdenService ordenService;

    @PostMapping
    public ResponseEntity<Orden> createOrden(@RequestBody Orden orden) {
        log.info("POST /ordenes - Creando nueva orden para usuario: {}", orden.getUsuarioId());
        Orden created = ordenService.createOrden(orden);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Orden>> getAllOrdenes() {
        log.info("GET /ordenes - Obteniendo todas las ordenes");
        return ResponseEntity.ok(ordenService.getAllOrdenes());
    }

    @GetMapping("/usuario/{id}")
    public ResponseEntity<List<Orden>> getOrdenesByUsuario(@PathVariable Long id) {
        log.info("GET /ordenes/usuario/{} - Obteniendo ordenes del usuario", id);
        return ResponseEntity.ok(ordenService.getOrdenesByUsuarioId(id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Orden> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        log.info("PUT /ordenes/{}/status - Actualizando status a: {}", id, status);
        return ordenService.updateStatus(id, status)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

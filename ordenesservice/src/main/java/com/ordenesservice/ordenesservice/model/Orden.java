package com.ordenesservice.ordenesservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orden {
    private Long id;
    private Long usuarioId;
    private List<Long> productosIds;
    private Double total;
    private String status;
    private LocalDateTime fecha;
}

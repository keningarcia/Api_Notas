package com.keningarcia.Api_Notas.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Nota {
    private Long id;
    private String titulo;
    private String contenido;
    private LocalDateTime fechaCreacion;
}

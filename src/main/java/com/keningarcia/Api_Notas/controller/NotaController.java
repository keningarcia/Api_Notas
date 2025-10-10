package com.keningarcia.Api_Notas.controller;

import com.keningarcia.Api_Notas.model.Nota;
import com.keningarcia.Api_Notas.service.NotaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    @GetMapping
    public List<Nota> listarNotas(){
        return notaService.listarNotas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Nota> obtenerNota(@PathVariable Long id){
        return notaService.obtenerNota(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Nota crearNota(@RequestBody Nota nota){
        return notaService.crearNota(nota.getTitulo(), nota.getContenido());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Nota> actualizarNota(@PathVariable Long id, @RequestBody Nota nota){
        return notaService.actualizarNota(id, nota.getTitulo(), nota.getContenido())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarNota(@PathVariable Long id) {
        return notaService.eliminarNota(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}

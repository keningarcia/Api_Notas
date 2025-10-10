package com.keningarcia.Api_Notas.service;

import com.keningarcia.Api_Notas.model.Nota;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class NotaService {
    private List<Nota> notas = new ArrayList<>();
    private Long nextId = 1L;

    public List<Nota> listarNotas(){
        return notas;
    }

    public Optional<Nota> obtenerNota(Long id){
        return notas.stream().filter(n -> n.getId().equals(id)).findFirst();
    }

    public Nota crearNota(String titulo, String contenido){
        Nota nota = new Nota(nextId++, titulo, contenido, LocalDateTime.now());
        notas.add(nota);
        return nota;
    }

    public Optional<Nota> actualizarNota(Long id, String titulo, String contenido) {
        return obtenerNota(id).map(nota -> {
            nota.setTitulo(titulo);
            nota.setContenido(contenido);
            return nota;
        });
    }
    public boolean eliminarNota(Long id) {
            return notas.removeIf(n -> n.getId().equals(id));
        }
    }

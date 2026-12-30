package com.bootcamp.todo_api.controller;


import com.bootcamp.todo_api.model.Tarea;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/tareas")
public class TareaController {
    private final Map<Long, Tarea> tareas= new LinkedHashMap<>();
    @GetMapping
    public List<Tarea> listar(
            @RequestParam(required = false) Boolean hecha) {

        if (hecha == null) {
            return new ArrayList<>(tareas.values());
        }

        return tareas.values().stream()
                .filter(t -> hecha.equals(t.hecha()))
                .toList();
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crear (@RequestBody Tarea tarea) {
        tareas.put(tarea.id(),tarea);
        return tarea;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> ver (@PathVariable Long id){
        Tarea t= tareas.get(id);
        return t == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(t);
    }

    @DeleteMapping ("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar (@PathVariable Long id) {
        tareas.remove(id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> Actualizar(
            @PathVariable Long id,@RequestBody Tarea cambios){
        Tarea t = tareas.get(id);
        if (t== null) return ResponseEntity.notFound().build();
        Tarea nueva =new Tarea(id,
                cambios.texto() != null ? cambios.texto() : t.texto(),
                cambios.hecha() != null ? cambios.hecha() : t.hecha());
        tareas.put(id,nueva);
        return ResponseEntity.ok(nueva);
    }
}

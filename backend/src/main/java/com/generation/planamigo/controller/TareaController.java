package com.generation.planamigo.controller;

import com.generation.planamigo.model.Tarea;
import com.generation.planamigo.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "*") // Permite la comunicación directa con tu frontend
public class TareaController {

    @Autowired
    private TareaRepository tareaRepository;

    // GET /api/tareas - Listar todas las tareas
    @GetMapping
    public List<Tarea> obtenerTodasLasTareas() {
        return tareaRepository.findAll();
    }

    // GET /api/tareas/{id} - Obtener una tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerTareaPorId(@PathVariable Long id) {
        Optional<Tarea> tarea = tareaRepository.findById(id);
        return tarea.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/tareas - Crear una nueva tarea
    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@RequestBody Tarea nuevaTarea) {
        Tarea tareaGuardada = tareaRepository.save(nuevaTarea);
        return new ResponseEntity<>(tareaGuardada, HttpStatus.CREATED);
    }

    // PUT /api/tareas/{id} - Actualizar una tarea existente
    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable Long id, @RequestBody Tarea datosActualizados) {
        return tareaRepository.findById(id).map(tareaExistente -> {
            tareaExistente.setNombre(datosActualizados.getNombre());
            tareaExistente.setDescripcion(datosActualizados.getDescripcion());
            tareaExistente.setAsignadoA(datosActualizados.getAsignadoA());
            tareaExistente.setFechaDeEntrega(datosActualizados.getFechaDeEntrega());
            tareaExistente.setEstado(datosActualizados.getEstado());
            Tarea tareaGuardada = tareaRepository.save(tareaExistente);
            return ResponseEntity.ok(tareaGuardada);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE /api/tareas/{id} - Eliminar una tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        if (tareaRepository.existsById(id)) {
            tareaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

package com.generation.planamigo.repository;

import com.generation.planamigo.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    // Métodos de búsqueda personalizados adicionales
    List<Tarea> findByEstado(String estado);
    List<Tarea> findByAsignadoAContainingIgnoreCase(String asignadoA);
}

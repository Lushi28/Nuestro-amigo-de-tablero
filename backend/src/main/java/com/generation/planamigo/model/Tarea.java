package com.generation.planamigo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.time.LocalDate;

/**
 * Clase POJO y Entidad JPA.
 * Al iniciar la aplicación, Spring Data JPA / Hibernate crea automáticamente
 * la tabla 'tareas' en la base de datos plan_amigo_db a partir de esta clase.
 */
@Entity
@Table(name = "tareas")
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 255)
    private String descripcion;

    @Column(name = "asignado_a", nullable = false, length = 120)
    private String asignadoA;

    @Column(name = "fecha_de_entrega", nullable = false)
    private LocalDate fechaDeEntrega;

    @Column(nullable = false, length = 50)
    private String estado;

    // 1. Constructor vacío por defecto (requerido por JPA / Hibernate)
    public Tarea() {
    }

    // 2. Constructor completo con ID
    public Tarea(Long id, String nombre, String descripcion, String asignadoA, LocalDate fechaDeEntrega, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.asignadoA = asignadoA;
        this.fechaDeEntrega = fechaDeEntrega;
        this.estado = estado;
    }

    // 3. Constructor sin ID para crear tareas nuevas
    public Tarea(String nombre, String descripcion, String asignadoA, LocalDate fechaDeEntrega, String estado) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.asignadoA = asignadoA;
        this.fechaDeEntrega = fechaDeEntrega;
        this.estado = estado;
    }

    // 4. Métodos Getters y Setters (Estructura POJO)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAsignadoA() {
        return asignadoA;
    }

    public void setAsignadoA(String asignadoA) {
        this.asignadoA = asignadoA;
    }

    public LocalDate getFechaDeEntrega() {
        return fechaDeEntrega;
    }

    public void setFechaDeEntrega(LocalDate fechaDeEntrega) {
        this.fechaDeEntrega = fechaDeEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", asignadoA='" + asignadoA + '\'' +
                ", fechaDeEntrega=" + fechaDeEntrega +
                ", estado='" + estado + '\'' +
                '}';
    }
}

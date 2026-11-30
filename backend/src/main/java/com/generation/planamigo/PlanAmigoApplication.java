package com.generation.planamigo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PlanAmigoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlanAmigoApplication.class, args);
        System.out.println("==================================================");
        System.out.println("🚀 Backend de Plan Amigo iniciado exitosamente!");
        System.out.println("📦 Conectado a MySQL: plan_amigo_db");
        System.out.println("🌐 API REST disponible en: http://localhost:8080/api/tareas");
        System.out.println("==================================================");
    }
}

package com.swagger.demo.controller;

// Importamos listas para almacenar las tareas en memoria
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;   // Para peticiones DELETE
import org.springframework.web.bind.annotation.GetMapping;      // Para peticiones GET
import org.springframework.web.bind.annotation.PathVariable;    // Para capturar variables en la URL
import org.springframework.web.bind.annotation.PostMapping;     // Para peticiones POST
import org.springframework.web.bind.annotation.PutMapping;      // Para peticiones PUT
import org.springframework.web.bind.annotation.RequestBody;     // Para recibir datos en formato JSON
import org.springframework.web.bind.annotation.RequestMapping;  // Ruta base del controlador
import org.springframework.web.bind.annotation.RestController;  // Indica que es un controlador REST

import com.swagger.demo.model.Tarea;

import io.swagger.v3.oas.annotations.Operation; // Documenta cada método
import io.swagger.v3.oas.annotations.tags.Tag;  // Agrupa el controlador en Swagger

// Indica que esta clase manejará peticiones REST
@RestController

// Ruta base para todas las operaciones de este controlador
// Todas las rutas comenzarán con /api/tareas
@RequestMapping("/api/tareas")

// Nombre y descripción que aparecerán en Swagger
@Tag(name = "Gestión de Tareas", description = "CRUD completo de una lista de tareas")
public class TareaController {

    private final List<Tarea> listaTareas = new ArrayList<>();

    // Método GET -> obtener todas las tareas
    @GetMapping

    // Descripción para Swagger
    @Operation(summary = "Listar tareas", description = "Obtiene todas las tareas registradas")
    public List<Tarea> getAll() {
        return listaTareas;
    }

    // Método POST -> crear una nueva tarea
    @PostMapping

    // Documentación para Swagger
    @Operation(summary = "Crear tarea", description = "Agrega una nueva tarea a la lista")
    public Tarea create(@RequestBody Tarea nuevaTarea) {
        listaTareas.add(nuevaTarea);
        return nuevaTarea;
    }

    // Método PUT -> actualizar una tarea existente
    // {id} significa que recibe el id desde la URL
    @PutMapping("/{id}")

    @Operation(summary = "Actualizar tarea", description = "Modifica una tarea existente usando su ID")
    public String update(@PathVariable Long id, @RequestBody Tarea tareaActualizada) {

        // @PathVariable obtiene el valor de la URL
        // @RequestBody recibe el JSON enviado

        // Aquí solo se simula la actualización
        return "Tarea con ID " + id + " actualizada correctamente.";
    }

    // Método DELETE -> eliminar una tarea
    @DeleteMapping("/{id}")

    @Operation(summary = "Eliminar tarea", description = "Borra una tarea de la lista")
    public String delete(@PathVariable Long id) {

        // Simulación de eliminación
        return "Tarea con ID " + id + " eliminada.";
    }
}
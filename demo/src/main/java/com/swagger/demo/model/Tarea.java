package com.swagger.demo.model;

public class Tarea {

   
    private Long id;
    private String descripcion;
    private boolean completada;
    
    //Metodo constructor
    public Tarea() {}

   //Metodo constructor con parametros
    public Tarea(Long id, String descripcion, boolean completada) {
        this.id = id;
        this.descripcion = descripcion;
        this.completada = completada;
    }

   //Getters y Setter para obtener y asignar el id y descripcion de la tarea
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }
    
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}
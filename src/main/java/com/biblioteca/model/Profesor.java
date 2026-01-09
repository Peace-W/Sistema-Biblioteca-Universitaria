package com.biblioteca.model;

public class Profesor extends Usuario {
    private String especialidad;

    public Profesor(int id, String nombre, String dni, String especialidad) {
        super(id, nombre, dni);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { 
        this.especialidad = especialidad; 
    }
}

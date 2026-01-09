package com.biblioteca.model;

public class Estudiante extends Usuario {
    private String codigoEstudiante;

    public Estudiante(int id, String nombre, String dni, String codigoEstudiante) {
        super(id, nombre, dni);
        this.codigoEstudiante = codigoEstudiante;
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public void setCodigoEstudiante(String codigoEstudiante) { 
        this.codigoEstudiante = codigoEstudiante; 
    }
}

package com.biblioteca.model;

public abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String dni;

    public Usuario(int id, String nombre, String dni) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
    }

    // Getters y Setters (Alt+Insert para generarlos)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
}

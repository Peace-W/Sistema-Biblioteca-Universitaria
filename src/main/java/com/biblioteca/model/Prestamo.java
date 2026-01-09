package com.biblioteca.model;

import java.time.LocalDate;

public class Prestamo {
    private int idPrestamo;
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaLimite;

    public Prestamo(int idPrestamo, Libro libro, Usuario usuario) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now(); 
        this.fechaLimite = fechaPrestamo.plusDays(7); 
    }

    public int getIdPrestamo() { return idPrestamo; }
    public Libro getLibro() { return libro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaLimite() { return fechaLimite; }

    public boolean esVencido() {
        return LocalDate.now().isAfter(fechaLimite);
    }
}

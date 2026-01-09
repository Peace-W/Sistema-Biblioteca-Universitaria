package com.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamos;

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
    }

    public Libro buscarLibro(int id) {
        for (Libro libro : libros) {
            if (libro.getIdLibro() == id) {
                return libro;
            }
        }
        return null;
    }

    public Usuario buscarUsuario(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }

    public void registrarPrestamo(Prestamo prestamo) {
        if (prestamo.getLibro().isDisponible()) {
            prestamos.add(prestamo);
            prestamo.getLibro().setDisponible(false);
        }
    }

    public List<Libro> getLibros() { return libros; }
    public List<Usuario> getUsuarios() { return usuarios; }
    public List<Prestamo> getPrestamos() { return prestamos; }
}
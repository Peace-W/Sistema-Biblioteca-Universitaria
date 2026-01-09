package com.biblioteca;

import com.biblioteca.controller.BibliotecaController;
import com.biblioteca.model.*;
import com.biblioteca.view.BibliotecaView;
import com.biblioteca.persistence.RepositorioJSON;

public class SistemaBiblioteca {
    public static void main(String[] args) {
        RepositorioJSON repo = new RepositorioJSON();
        Biblioteca modelo = repo.cargarDatos();

        if (modelo == null) {
            modelo = new Biblioteca();
            
            modelo.getLibros().add(new Libro(1, "Cien años de soledad", "Gabriel García Márquez", "978-8437604947"));
            modelo.getLibros().add(new Libro(2, "Don Quijote de la Mancha", "Miguel de Cervantes", "978-8424113496"));
            modelo.getLibros().add(new Libro(3, "El Principito", "Antoine de Saint-Exupéry", "978-8478887197"));
            
            modelo.getUsuarios().add(new Estudiante(101, "Juan Pérez", "12345678A", "EST-2024001"));
            modelo.getUsuarios().add(new Profesor(201, "Dra. Ana Gómez", "87654321B", "Literatura"));
        }

        BibliotecaView vista = new BibliotecaView();

        BibliotecaController controlador = new BibliotecaController(vista, modelo);

        vista.setTitle("Sistema de Biblioteca Universitaria - ISAM");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
}

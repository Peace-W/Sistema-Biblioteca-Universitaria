package com.biblioteca.controller;

import com.biblioteca.model.*;
import com.biblioteca.view.BibliotecaView;
import com.biblioteca.persistence.RepositorioJSON;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BibliotecaController {
    private BibliotecaView vista;
    private Biblioteca modelo;

    public BibliotecaController(BibliotecaView vista, Biblioteca modelo) {
    this.vista = vista;
    this.modelo = modelo;

    this.vista.btnRegistrarPrestamo.addActionListener(e -> registrarNuevoPrestamo());
    this.vista.btnBuscarLibro.addActionListener(e -> filtrarLibros());
    this.vista.btnGuardar.addActionListener(e -> guardarDatos());
    this.vista.btnDevolverLibro.addActionListener(e -> devolverLibro());
    
    this.vista.btnReportes.addActionListener(e -> {
        ReportesController reportes = new ReportesController(modelo, vista);
        reportes.generarReporteLibrosMasPrestados();
    });
    
    verificarVencimientos();
    
    actualizarTablas(modelo.getLibros());
}


    private void filtrarLibros() {
        String texto = vista.txtBuscarLibro.getText().toLowerCase();
        
        List<Libro> filtrados = modelo.getLibros().stream()
            .filter(l -> l.getTitulo().toLowerCase().contains(texto) || 
                         l.getAutor().toLowerCase().contains(texto))
            .collect(Collectors.toList());
        
        actualizarTablas(filtrados);
    }


    private void registrarNuevoPrestamo() {
        try {

            int idLibro = Integer.parseInt(vista.txtIdLibroPrestamo.getText());
            int idUsuario = Integer.parseInt(vista.txtIdUsuarioPrestamo.getText());

          
            Libro libro = modelo.buscarLibro(idLibro);
            Usuario usuario = modelo.buscarUsuario(idUsuario);

            if (libro != null && usuario != null) {
                if (libro.isDisponible()) { 
                    Prestamo p = new Prestamo(modelo.getPrestamos().size() + 1, libro, usuario);
                    modelo.registrarPrestamo(p);
                    JOptionPane.showMessageDialog(vista, "✅ ¡Préstamo exitoso! Devuelve en 7 días");
                    actualizarTablas(modelo.getLibros()); // Actualizar todas las tablas
                } else {
                    JOptionPane.showMessageDialog(vista, "❌ El libro ya está prestado");
                }
            } else {
                JOptionPane.showMessageDialog(vista, "❌ Libro o Usuario no encontrado");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "⚠️ Ingresa solo números en los IDs");
        }
    }

    private void guardarDatos() {
        RepositorioJSON repo = new RepositorioJSON();
        repo.guardarDatos(modelo);
        JOptionPane.showMessageDialog(vista, "💾 Datos guardados en JSON");
    }


    public void actualizarTablas(List<Libro> listaLibros) {
        
        DefaultTableModel modeloLibros = (DefaultTableModel) vista.tablaLibros.getModel();
        modeloLibros.setRowCount(0); 
        
        for (Libro l : listaLibros) {
            modeloLibros.addRow(new Object[]{
                l.getIdLibro(), 
                l.getTitulo(), 
                l.getAutor(), 
                l.getIsbn(), 
                l.isDisponible() ? "📗 Libre" : "📕 Prestado"
            });
        }

        DefaultTableModel modeloUsuarios = (DefaultTableModel) vista.tablaUsuarios.getModel();
        modeloUsuarios.setRowCount(0);
        
        for (Usuario u : modelo.getUsuarios()) {
            String tipo = (u instanceof Estudiante) ? "👨‍🎓 Estudiante" : "👨‍🏫 Profesor";
            modeloUsuarios.addRow(new Object[]{
                u.getId(), 
                u.getNombre(), 
                u.getDni(), 
                tipo
            });
        }

        DefaultTableModel modeloPrestamos = (DefaultTableModel) vista.tablaPrestamos.getModel();
        modeloPrestamos.setRowCount(0);
        
        for (Prestamo p : modelo.getPrestamos()) {
            modeloPrestamos.addRow(new Object[]{
                p.getIdPrestamo(),
                p.getLibro().getTitulo(),
                p.getUsuario().getNombre(),
                p.getFechaPrestamo(),
                p.getFechaLimite()
            });
        }
    }
   
    private void verificarVencimientos() {
    StringBuilder alertas = new StringBuilder();
    for (Prestamo p : modelo.getPrestamos()) {
        if (p.esVencido()) {
            alertas.append("⚠️ PRÉSTAMO VENCIDO:\n")
                  .append("Libro: ").append(p.getLibro().getTitulo()).append("\n")
                  .append("Usuario: ").append(p.getUsuario().getNombre()).append("\n")
                  .append("Vencido desde: ").append(p.getFechaLimite()).append("\n\n");
        }
    }
    
    if (alertas.length() > 0) {
        JOptionPane.showMessageDialog(vista, 
            alertas.toString(), 
            "ALERTA: Préstamos Vencidos", 
            JOptionPane.WARNING_MESSAGE);
    }
}
    private void devolverLibro() {
    try {
        int idPrestamo = Integer.parseInt(vista.txtIdPrestamoDevolver.getText());
        
        Prestamo prestamoADevolver = null;
        for (Prestamo p : modelo.getPrestamos()) {
            if (p.getIdPrestamo() == idPrestamo) {
                prestamoADevolver = p;
                break;
            }
        }
        
        if (prestamoADevolver != null) {
            prestamoADevolver.getLibro().setDisponible(true);
            
            modelo.getPrestamos().remove(prestamoADevolver);
            
            if (prestamoADevolver.esVencido()) {
                long diasRetraso = ChronoUnit.DAYS.between(
                    prestamoADevolver.getFechaLimite(), 
                    LocalDate.now()
                );
                double multa = diasRetraso * 1.50;
                
                JOptionPane.showMessageDialog(vista, 
                    "✅ Libro devuelto.\n" +
                    "⚠️ MULTA POR RETRASO: $" + multa + "\n" +
                    "Días de retraso: " + diasRetraso);
            } else {
                JOptionPane.showMessageDialog(vista, "✅ Libro devuelto exitosamente.");
            }
            
            actualizarTablas(modelo.getLibros());
            
        } else {
            JOptionPane.showMessageDialog(vista, "❌ ID de préstamo no encontrado.");
        }
        
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(vista, "⚠️ Ingresa un número válido para el ID.");
    }
}
}
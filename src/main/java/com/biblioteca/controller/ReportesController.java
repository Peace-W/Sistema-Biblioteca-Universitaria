package com.biblioteca.controller;

import com.biblioteca.model.*;
import com.biblioteca.view.BibliotecaView;
import javax.swing.JOptionPane;
import java.util.*;

public class ReportesController {
    private Biblioteca modelo;
    private BibliotecaView vista;

    public ReportesController(Biblioteca modelo, BibliotecaView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void generarReporteLibrosMasPrestados() {
        Map<String, Integer> conteo = new HashMap<>();
        
        for (Prestamo p : modelo.getPrestamos()) {
            String titulo = p.getLibro().getTitulo();
            conteo.put(titulo, conteo.getOrDefault(titulo, 0) + 1);
        }
        
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(conteo.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        

        StringBuilder reporte = new StringBuilder("📊 LIBROS MÁS PRESTADOS:\n\n");
        for (int i = 0; i < Math.min(5, lista.size()); i++) {
            reporte.append(i+1).append(". ")
                  .append(lista.get(i).getKey())
                  .append(" - ")
                  .append(lista.get(i).getValue())
                  .append(" préstamos\n");
        }
        
        if (lista.isEmpty()) {
            reporte.append("No hay préstamos registrados.");
        }
        
        JOptionPane.showMessageDialog(vista, reporte.toString(), "Reporte", JOptionPane.INFORMATION_MESSAGE);
    }

    public void generarReportePrestamosVencidos() {
        StringBuilder reporte = new StringBuilder("⚠️ PRÉSTAMOS VENCIDOS:\n\n");
        int contador = 0;
        
        for (Prestamo p : modelo.getPrestamos()) {
            if (p.esVencido()) {
                contador++;
                long diasVencido = java.time.temporal.ChronoUnit.DAYS.between(
                    p.getFechaLimite(), 
                    java.time.LocalDate.now()
                );
                
                reporte.append(contador).append(". ")
                      .append("Libro: ").append(p.getLibro().getTitulo()).append("\n")
                      .append("   Usuario: ").append(p.getUsuario().getNombre()).append("\n")
                      .append("   Vencido hace: ").append(diasVencido).append(" días\n\n");
            }
        }
        
        if (contador == 0) {
            reporte.append("No hay préstamos vencidos. ¡Excelente!");
        }
        
        JOptionPane.showMessageDialog(vista, reporte.toString(), "Préstamos Vencidos", JOptionPane.WARNING_MESSAGE);
    }
}
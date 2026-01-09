package com.biblioteca.persistence;

import com.biblioteca.model.Biblioteca;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;

public class RepositorioJSON {
    private String rutaArchivo = "datos_biblioteca.json";
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void guardarDatos(Biblioteca biblioteca) {
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            gson.toJson(biblioteca, writer);
            System.out.println("✅ Datos guardados en JSON");
        } catch (IOException e) {
            System.err.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    public Biblioteca cargarDatos() {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return null; // No hay archivo previo
        }

        try (FileReader reader = new FileReader(rutaArchivo)) {
            return gson.fromJson(reader, Biblioteca.class);
        } catch (IOException e) {
            System.err.println("❌ Error al cargar: " + e.getMessage());
            return null;
        }
    }
}
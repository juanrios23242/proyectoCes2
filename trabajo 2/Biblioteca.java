package com.tuapp.demo.models;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private String ubicacion;
    private int capacidad;
    private int anioFundacion;
    private List<Libro> libros;
    
    public Biblioteca(String nombre, String ubicacion, int capacidad, int anioFundacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.anioFundacion = anioFundacion;
        this.libros = new ArrayList<>();
    }
    
    public void agregarLibro(Libro libro) {
        this.libros.add(libro);
    }
    
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public int getCapacidad() { return capacidad; }
    public int getAnioFundacion() { return anioFundacion; }
    public List<Libro> getLibros() { return libros; }
    
    @Override
    public String toString() {
        return nombre + " - " + ubicacion + " (" + libros.size() + " libros)";
    }
}
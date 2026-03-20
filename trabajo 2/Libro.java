package com.tuapp.demo.models;

public class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private int anioPublicacion;
    
    public Libro(String titulo, String autor, int paginas, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.anioPublicacion = anioPublicacion;
    }
    
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getPaginas() { return paginas; }
    public int getAnioPublicacion() { return anioPublicacion; }
    
    @Override
    public String toString() {
        return titulo + " por " + autor + " (" + paginas + " págs)";
    }
}
package com.tuapp.demo.repositories;

import com.tuapp.demo.models.Biblioteca;
import com.tuapp.demo.models.Libro;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DatosRepositorio {
    
    private List<Biblioteca> bibliotecas = new ArrayList<>();
    
    @PostConstruct
    public void init() {
        for (int i = 1; i <= 20; i++) {
            Biblioteca bib = new Biblioteca(
                "Biblioteca #" + i,
                "Ciudad " + (char)('A' + i % 26),
                100 + i * 10,
                1900 + i
            );
            
            int cantidadLibros = i % 5;
            
            for (int j = 0; j < cantidadLibros; j++) {
                bib.agregarLibro(new Libro(
                    "Libro " + i + "-" + (j+1),
                    "Autor " + (char)('A' + j),
                    200 + j * 50,
                    2000 + j
                ));
            }
            bibliotecas.add(bib);
        }
    }
    
    public List<Biblioteca> getAll() {
        return bibliotecas;
    }
}
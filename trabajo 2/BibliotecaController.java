package com.tuapp.demo.controllers;

import com.tuapp.demo.models.Biblioteca;
import com.tuapp.demo.models.Libro;
import com.tuapp.demo.repositories.DatosRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class BibliotecaController {
    
    @Autowired
    private DatosRepositorio repositorio;
    
    @GetMapping("/peticion1")
    public String peticion1(Model model) {
        List<Biblioteca> bibliotecas = repositorio.getAll();
        String nombres = bibliotecas.stream()
                .map(Biblioteca::getNombre)
                .collect(Collectors.joining(", "));
        model.addAttribute("resultado", nombres);
        return "resultado";
    }
    
    @GetMapping("/peticion2")
    public String peticion2(Model model) {
        List<Biblioteca> bibliotecas = repositorio.getAll();
        List<Libro> todosLosLibros = bibliotecas.stream()
                .flatMap(b -> b.getLibros().stream())
                .collect(Collectors.toList());
        
        if (!todosLosLibros.isEmpty()) {
            long conteo = todosLosLibros.size();
            int suma = todosLosLibros.stream().mapToInt(Libro::getPaginas).sum();
            double promedio = todosLosLibros.stream().mapToInt(Libro::getPaginas).average().orElse(0);
            int min = todosLosLibros.stream().mapToInt(Libro::getPaginas).min().orElse(0);
            int max = todosLosLibros.stream().mapToInt(Libro::getPaginas).max().orElse(0);
            
            model.addAttribute("conteo", conteo);
            model.addAttribute("suma", suma);
            model.addAttribute("promedio", String.format("%.2f", promedio));
            model.addAttribute("min", min);
            model.addAttribute("max", max);
        }
        return "estadisticas";
    }
    
    @GetMapping("/peticion3")
    public String peticion3(Model model) {
        List<Biblioteca> bibliotecas = repositorio.getAll();
        List<Libro> todosLosLibros = bibliotecas.stream()
                .flatMap(b -> b.getLibros().stream())
                .collect(Collectors.toList());
        List<String> titulos = todosLosLibros.stream()
                .map(Libro::getTitulo)
                .collect(Collectors.toList());
        model.addAttribute("libros", todosLosLibros);
        model.addAttribute("titulos", titulos);
        return "lista-libros";
    }
    
    @GetMapping("/peticion4")
    public String peticion4(Model model) {
        List<Biblioteca> bibliotecas = repositorio.getAll();
        boolean haySinLibros = bibliotecas.stream()
                .anyMatch(b -> b.getLibros().isEmpty());
        boolean hayConMasDeUno = bibliotecas.stream()
                .anyMatch(b -> b.getLibros().size() > 1);
        boolean ningunaConMasDeTres = bibliotecas.stream()
                .noneMatch(b -> b.getLibros().size() > 3);
        model.addAttribute("haySinLibros", haySinLibros);
        model.addAttribute("hayConMasDeUno", hayConMasDeUno);
        model.addAttribute("ningunaConMasDeTres", ningunaConMasDeTres);
        return "consultas";
    }
    
    @GetMapping("/peticion5")
    public String peticion5(Model model) {
        List<Biblioteca> bibliotecas = repositorio.getAll();
        Libro libroMasLargo = bibliotecas.stream()
                .flatMap(b -> b.getLibros().stream())
                .max((l1, l2) -> Integer.compare(l1.getPaginas(), l2.getPaginas()))
                .orElse(null);
        model.addAttribute("libroDestacado", libroMasLargo);
        return "destacado";
    }
}
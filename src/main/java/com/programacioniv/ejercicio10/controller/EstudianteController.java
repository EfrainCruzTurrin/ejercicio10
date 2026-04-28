/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.programacioniv.ejercicio10.controller;

import com.programacioniv.ejercicio10.models.Estudiante;
import com.programacioniv.ejercicio10.repostory.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @GetMapping
    public Iterable<Estudiante> listar() {
        return estudianteRepository.findAll();
    }
}
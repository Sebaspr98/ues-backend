package com.ues.backend.controller;

import com.ues.backend.dto.EstudianteRequest;
import com.ues.backend.model.Estudiante;
import com.ues.backend.service.EstudianteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public List<Estudiante> listarEstudiantes() {
        return estudianteService.listarEstudiantes();
    }

    @PostMapping
    public Estudiante crearEstudiante(@RequestBody EstudianteRequest request) {
        return estudianteService.crearEstudiante(request);
    }
}
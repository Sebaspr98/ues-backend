package com.ues.backend.service;

import com.ues.backend.builder.EstudianteBuilder;
import com.ues.backend.dto.EstudianteRequest;
import com.ues.backend.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstudianteService {

    private final List<Estudiante> estudiantes = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Estudiante> listarEstudiantes() {
        return estudiantes;
    }

    public Estudiante crearEstudiante(EstudianteRequest request) {

        Estudiante estudiante = new EstudianteBuilder()
                .id(contadorId++)
                .nombre(request.getNombre())
                .correo(request.getCorreo())
                .pais(request.getPais())
                .build();

        estudiantes.add(estudiante);

        return estudiante;
    }
}
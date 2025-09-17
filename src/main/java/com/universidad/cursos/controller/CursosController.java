package com.universidad.cursos.controller;

import com.universidad.cursos.model.entity.Curso;
import com.universidad.cursos.model.entity.Estudiante;
import com.universidad.cursos.model.service.CursosServiceIface;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/cursos")
public class CursosController {
    private final CursosServiceIface cursosService;

    public CursosController(javax.sql.DataSource dataSource) {
        this.cursosService = new com.universidad.cursos.model.service.CursosService(dataSource);
    }

    @GetMapping("")
    public List<Curso> listarCursos() {
        return cursosService.listarCursos();
    }

    @GetMapping("/{id}/estudiantes")
    public List<Estudiante> listarEstudiantesPorCurso(@PathVariable Long id) {
        return cursosService.listarEstudiantesPorCurso(id);
    }
}


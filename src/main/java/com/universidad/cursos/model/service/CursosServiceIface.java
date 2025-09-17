package com.universidad.cursos.model.service;

import com.universidad.cursos.model.entity.Curso;
import com.universidad.cursos.model.entity.Estudiante;
import java.util.List;

public interface CursosServiceIface {
    List<Curso> listarCursos();
    List<Estudiante> listarEstudiantesPorCurso(Long cursoId);
}

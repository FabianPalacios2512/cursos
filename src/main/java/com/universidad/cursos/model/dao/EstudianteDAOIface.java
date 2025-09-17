package com.universidad.cursos.model.dao;

import com.universidad.cursos.model.entity.Estudiante;
import java.util.List;

public interface EstudianteDAOIface {
    List<Estudiante> findByCursoId(Long cursoId);
}

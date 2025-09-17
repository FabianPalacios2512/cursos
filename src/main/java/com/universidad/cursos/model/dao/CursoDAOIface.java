package com.universidad.cursos.model.dao;

import com.universidad.cursos.model.entity.Curso;
import java.util.List;

public interface CursoDAOIface {
    List<Curso> findAll();
    Curso findById(Long id);
}

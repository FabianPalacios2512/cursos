package com.universidad.cursos.model.service;

import com.universidad.cursos.model.dao.CursoDAOIface;
import com.universidad.cursos.model.dao.EstudianteDAOIface;
import com.universidad.cursos.model.entity.Curso;
import com.universidad.cursos.model.entity.Estudiante;
import java.util.List;

public class CursosService implements CursosServiceIface {
    private final CursoDAOIface cursoDAO;
    private final EstudianteDAOIface estudianteDAO;

    public CursosService(javax.sql.DataSource dataSource) {
        try {
            java.sql.Connection connection = dataSource.getConnection();
            this.cursoDAO = new com.universidad.cursos.model.dao.CursoDAOImpl(connection);
            this.estudianteDAO = new com.universidad.cursos.model.dao.EstudianteDAOImpl(connection);
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("No se pudo obtener la conexión a la base de datos", e);
        }
    }

    @Override
    public List<Curso> listarCursos() {
        return cursoDAO.findAll();
    }

    @Override
    public List<Estudiante> listarEstudiantesPorCurso(Long cursoId) {
        return estudianteDAO.findByCursoId(cursoId);
    }
}

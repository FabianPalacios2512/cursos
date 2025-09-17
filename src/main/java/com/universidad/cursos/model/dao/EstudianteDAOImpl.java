package com.universidad.cursos.model.dao;

import com.universidad.cursos.model.entity.Estudiante;
import com.universidad.cursos.model.entity.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAOImpl implements EstudianteDAOIface {
    private final Connection connection;

    public EstudianteDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Estudiante> findByCursoId(Long cursoId) {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre, e.correo, c.id as curso_id, c.nombre as curso_nombre, c.descripcion as curso_descripcion FROM estudiantes e JOIN cursos c ON e.curso_id = c.id WHERE c.id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, cursoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Estudiante est = new Estudiante();
                    est.setId(rs.getLong("id"));
                    est.setNombre(rs.getString("nombre"));
                    est.setCorreo(rs.getString("correo"));
                    Curso curso = new Curso();
                    curso.setId(rs.getLong("curso_id"));
                    curso.setNombre(rs.getString("curso_nombre"));
                    curso.setDescripcion(rs.getString("curso_descripcion"));
                    est.setCurso(curso);
                    estudiantes.add(est);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estudiantes;
    }
}

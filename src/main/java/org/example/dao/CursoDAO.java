package org.example.dao;

import org.example.database.database_connection;
import org.example.model.Curso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

public class CursoDAO {

    public void crearCurso(Curso curso) {
        String sql = "INSERT INTO cursos (nombre, profesor, creditos) VALUES (?, ?, ?)";

        try{
            Connection conn = database_connection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, curso.getNombre());
            ps.setString(2, curso.getProfesor());
            ps.setInt(3, curso.getCreditos());

            ps.executeUpdate();

            ps.close();
            conn.close();
            System.out.println("Curso insertado con exito");
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("Error al crear el curso: " + e.getMessage(), e);

        }

    }
    public List<Curso> consultarCursos() {

        List<Curso> cursos = new java.util.ArrayList<>();
        String sql = "SELECT * FROM cursos";

        try {
            Connection conn = database_connection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Curso curso = new Curso(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("profesor"),
                        rs.getInt("creditos")
                );
                cursos.add(curso);
            }
            // Lógica para consultar todos los cursos de la base de datos
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("Error al consultar los cursos: " + e.getMessage(), e);
        }
        return cursos;
    }
    public void actualizarProfesor(int id, String profesor){

        String sql = "UPDATE cursos SET profesor = ? WHERE id = ?";
        try{
            Connection conn = database_connection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, profesor);
            ps.setInt(2, id);

            ps.executeUpdate();

            ps.close();
            conn.close();
            System.out.println("Profesor actualizado con exito");
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("Error al actualizar el profesor: " + e.getMessage(), e);
        }
    }
    public void eliminarCurso(int id) {
        String sql = "DELETE FROM cursos WHERE id = ?";
        try {
            Connection conn = database_connection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();
            conn.close();

            System.out.println("Curso eliminado con exito");
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("Error al eliminar el curso: " + e.getMessage(), e);
        }
    }
}

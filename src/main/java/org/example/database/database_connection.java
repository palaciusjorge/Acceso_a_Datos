package org.example.database;

import java.sql.Connection;

public class database_connection {
    private static final String URL = "jdbc:postgresql://localhost:5432/jdbc_clase";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Palacios11698";

    public static Connection conectar(){
        try {
            return java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("Error de conexion: " + e.getMessage(), e);
        }
    }

}

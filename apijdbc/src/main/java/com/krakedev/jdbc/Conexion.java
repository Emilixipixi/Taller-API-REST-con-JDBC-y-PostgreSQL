package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Conexion {
    private static final Logger log = LoggerFactory.getLogger(Conexion.class);
    
    private static final String URL = "jdbc:postgresql://localhost:5432/videojuegos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            log.info("Conexión realizada");
            return conn;
        } catch (ClassNotFoundException | SQLException e) {
            log.error("Error al conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }
}
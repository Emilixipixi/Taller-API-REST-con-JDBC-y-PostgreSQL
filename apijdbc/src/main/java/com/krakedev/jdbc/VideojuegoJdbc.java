package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.krakedev.jdbc.Conexion;
import com.krakdev.videojuegos.entidades.Videojuego;

public class VideojuegoJdbc {
    private static final Logger log = LoggerFactory.getLogger(VideojuegoJdbc.class);

    public Videojuego insertar(Videojuego videojuego) {
        String sql = "INSERT INTO videojuegos(codigo, nombre, plataforma, precio, disponible, genero) VALUES(?,?,?,?,?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = Conexion.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, videojuego.getCodigo());
            ps.setString(2, videojuego.getNombre());
            ps.setString(3, videojuego.getPlataforma());
            ps.setDouble(4, videojuego.getPrecio());
            ps.setBoolean(5, videojuego.isDisponible());
            ps.setString(6, videojuego.getGenero());
            ps.executeUpdate();
            log.info("Videojuego insertado");
            return videojuego;
        } catch (SQLException e) {
            log.error("Error al insertar: " + e.getMessage());
            return null;
        } finally {
            cerrarRecursos(ps, conn);
        }
    }

    public List<Videojuego> listar() {
        List<Videojuego> lista = new ArrayList<>();
        String sql = "SELECT * FROM videojuegos";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = Conexion.conectar();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Videojuego v = new Videojuego(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("plataforma"),
                    rs.getDouble("precio"),
                    rs.getBoolean("disponible"),
                    rs.getString("genero")
                );
                lista.add(v);
            }
            return lista;
        } catch (SQLException e) {
            log.error("Error al listar: " + e.getMessage());
            return lista;
        } finally {
            cerrarRecursos(rs, ps, conn);
        }
    }

    public Videojuego buscar(String codigo) {
        String sql = "SELECT * FROM videojuegos WHERE codigo = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = Conexion.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, codigo);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Videojuego(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("plataforma"),
                    rs.getDouble("precio"),
                    rs.getBoolean("disponible"),
                    rs.getString("genero")
                );
            }
            return null;
        } catch (SQLException e) {
            log.error("Error al buscar: " + e.getMessage());
            return null;
        } finally {
            cerrarRecursos(rs, ps, conn);
        }
    }

    public Videojuego actualizar(Videojuego videojuego) {
        String sql = "UPDATE videojuegos SET nombre=?, plataforma=?, precio=?, disponible=?, genero=? WHERE codigo=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = Conexion.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, videojuego.getNombre());
            ps.setString(2, videojuego.getPlataforma());
            ps.setDouble(3, videojuego.getPrecio());
            ps.setBoolean(4, videojuego.isDisponible());
            ps.setString(5, videojuego.getGenero());
            ps.setString(6, videojuego.getCodigo());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                return videojuego;
            }
            return null;
        } catch (SQLException e) {
            log.error("Error al actualizar");
            return null;
        } finally {
            cerrarRecursos(ps, conn);
        }
    }

    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM videojuegos WHERE codigo = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = Conexion.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, codigo);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            log.error("Error al eliminar");
            return false;
        } finally {
            cerrarRecursos(ps, conn);
        }
    }

    private void cerrarRecursos(AutoCloseable... recursos) {
        for (AutoCloseable r : recursos) {
            if (r != null) {
                try { r.close(); } catch (Exception e) {}
            }
        }
    }
}
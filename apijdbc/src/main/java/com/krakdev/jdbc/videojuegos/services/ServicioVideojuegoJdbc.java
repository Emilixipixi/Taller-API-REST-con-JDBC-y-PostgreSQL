package com.krakdev.jdbc.videojuegos.services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.krakedev.jdbc.VideojuegoJdbc;
import com.krakdev.videojuegos.entidades.Videojuego;

@Service
public class ServicioVideojuegoJdbc {
    private final VideojuegoJdbc videojuegoJdbc = new VideojuegoJdbc();

    public Videojuego crear(Videojuego videojuego) {
        return videojuegoJdbc.insertar(videojuego);
    }

    public List<Videojuego> listar() {
        return videojuegoJdbc.listar();
    }

    public Videojuego buscarPorCodigo(String codigo) {
        return videojuegoJdbc.buscar(codigo);
    }

    public Videojuego actualizar(Videojuego videojuego) {
        return videojuegoJdbc.actualizar(videojuego);
    }

    public boolean eliminar(String codigo) {
        return videojuegoJdbc.eliminar(codigo);
    }
}
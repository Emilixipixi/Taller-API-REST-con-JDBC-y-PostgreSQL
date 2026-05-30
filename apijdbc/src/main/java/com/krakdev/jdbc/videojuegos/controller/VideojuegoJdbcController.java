package com.krakdev.jdbc.videojuegos.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.krakdev.jdbc.videojuegos.services.ServicioVideojuegoJdbc;
import com.krakdev.videojuegos.entidades.Videojuego;

@RestController
@RequestMapping("/jdbc/videojuegos")
public class VideojuegoJdbcController {

    private final ServicioVideojuegoJdbc servicio = new ServicioVideojuegoJdbc();

    @PostMapping
    public ResponseEntity<Videojuego> crear(@RequestBody Videojuego videojuego) {
        Videojuego creado = servicio.crear(videojuego);
        if (creado != null) {
            return new ResponseEntity<>(creado, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public List<Videojuego> listar() {
        return servicio.listar();
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Videojuego> buscarPorCodigo(@PathVariable String codigo) {
        Videojuego v = servicio.buscarPorCodigo(codigo);
        if (v != null) {
            return new ResponseEntity<>(v, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<Videojuego> actualizar(@PathVariable String codigo, @RequestBody Videojuego videojuego) {
        videojuego.setCodigo(codigo);
        Videojuego actualizado = servicio.actualizar(videojuego);
        if (actualizado != null) {
            return new ResponseEntity<>(actualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> eliminar(@PathVariable String codigo) {
        boolean eliminado = servicio.eliminar(codigo);
        if (eliminado) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
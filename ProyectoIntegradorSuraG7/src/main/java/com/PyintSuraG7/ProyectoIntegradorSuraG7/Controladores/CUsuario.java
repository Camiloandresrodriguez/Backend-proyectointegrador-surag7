package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.ERol;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuario;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class CUsuario {

    @Autowired
    private SUsuario servicio;

    // CONSTRUCTOR
    public CUsuario(SUsuario servicio) {
        this.servicio = servicio;
    }

    // LISTAR TODOS LOS USUARIOS
    @GetMapping
    public ResponseEntity<?> listarUsuarios() {

        try {

            List<MUsuario> usuarios = this.servicio.listar();

            return ResponseEntity.ok(usuarios);

        } catch (Exception error) {

            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    // BUSCAR USUARIO POR ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarUsuario(@PathVariable String id) {

        try {

            MUsuario usuario = this.servicio.buscar(id);

            return ResponseEntity.ok(usuario);

        } catch (Exception error) {

            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    // CREAR USUARIO
    @PostMapping
    public ResponseEntity<?> guardarUsuario(@RequestBody MUsuario usuario) {

        try {

            MUsuario usuarioGuardado = this.servicio.guardar(usuario);

            return ResponseEntity.ok(usuarioGuardado);

        } catch (Exception error) {

            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    // ACTUALIZAR USUARIO
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable String id,
            @RequestBody MUsuario datosUsuario) {

        try {

            MUsuario usuarioActualizado =
                    this.servicio.actualizar(id, datosUsuario);

            return ResponseEntity.ok(usuarioActualizado);

        } catch (Exception error) {

            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    // ELIMINAR USUARIO
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(
            @PathVariable String id,
            @RequestParam ERol rolSolicitante) {

        try {

            Boolean eliminado =
                    this.servicio.eliminar(id, rolSolicitante);

            return ResponseEntity.ok(eliminado);

        } catch (Exception error) {

            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}
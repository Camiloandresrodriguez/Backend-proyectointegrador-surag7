package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuariomensaje;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SUsuariomensaje;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/usuario-mensajes")
public class CUsuariomensaje {

    @Autowired
    private SUsuariomensaje servicio;

    public CUsuariomensaje(SUsuariomensaje servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarUsuarioMensajes() {
        try {
            return ResponseEntity.ok(this.servicio.consultageneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarUsuarioMensaje(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualid(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarUsuarioMensaje(@RequestBody MUsuariomensaje usuarioMensaje) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(usuarioMensaje));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularUsuarioMensaje(@PathVariable String id, @RequestBody Map<String, String> datos) {
        try {
            MUsuariomensaje usuarioMensaje = new MUsuariomensaje();
            usuarioMensaje.setActivousuariomensaje(datos.get("activousuariomensaje"));
            return ResponseEntity.ok(this.servicio.anular(usuarioMensaje, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuarioMensaje(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MMensajesDirectos;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SMensajesDirectos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/mensajes-directos")
public class CMensajesDirectos {

    @Autowired
    private SMensajesDirectos servicio;

    public CMensajesDirectos(SMensajesDirectos servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarMensajes() {
        try {
            return ResponseEntity.ok(this.servicio.consultageneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarMensaje(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividual(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<?> buscarMensajesPorTitulo(@PathVariable String titulo) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualtitulo(titulo));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarMensaje(@RequestBody MMensajesDirectos mensaje) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(mensaje));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarMensaje(@PathVariable String id, @RequestBody MMensajesDirectos mensaje) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(mensaje, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularMensaje(@PathVariable String id, @RequestBody Map<String, String> datos) {
        try {
            MMensajesDirectos mensaje = new MMensajesDirectos();
            mensaje.setActivomensaje(datos.get("activomensaje"));
            return ResponseEntity.ok(this.servicio.anular(mensaje, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarMensaje(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

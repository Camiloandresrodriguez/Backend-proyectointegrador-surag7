package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MComentariosForos;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SComentariosForos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/comentarios-foros")
public class CComentariosForos {

    @Autowired
    private SComentariosForos servicio;

    public CComentariosForos(SComentariosForos servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarComentarios() {
        try {
            return ResponseEntity.ok(this.servicio.consultageneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarComentario(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualid(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarComentario(@RequestBody MComentariosForos comentario) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(comentario));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularComentario(@PathVariable String id, @RequestBody Map<String, String> datos) {
        try {
            MComentariosForos comentario = new MComentariosForos();
            comentario.setActivo(datos.get("activo"));
            return ResponseEntity.ok(this.servicio.anular(comentario, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarComentario(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

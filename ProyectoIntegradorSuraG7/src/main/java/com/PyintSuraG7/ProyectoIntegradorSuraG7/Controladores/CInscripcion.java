package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MInscripcion;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SInscripcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/inscripciones")
public class CInscripcion {

    @Autowired
    private SInscripcion servicio;

    public CInscripcion(SInscripcion servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarInscripciones() {
        try {
            return ResponseEntity.ok(this.servicio.consultaGeneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarInscripcion(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualId(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarInscripcion(@RequestBody MInscripcion inscripcion) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(inscripcion));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularInscripcion(@PathVariable Long id, @RequestBody Map<String, String> datos) {
        try {
            MInscripcion inscripcion = new MInscripcion();
            inscripcion.setAnularinscripcion(datos.get("anularinscripcion"));
            return ResponseEntity.ok(this.servicio.anular(inscripcion, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

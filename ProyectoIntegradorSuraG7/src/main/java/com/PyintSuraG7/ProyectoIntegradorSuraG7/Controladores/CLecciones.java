package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MLecciones;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SLecciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lecciones")
public class CLecciones {

    @Autowired
    private SLecciones servicio;

    public CLecciones(SLecciones servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarLecciones() {
        try {
            return ResponseEntity.ok(this.servicio.consultaGeneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarLeccion(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualId(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<?> buscarLeccionesPorTitulo(@PathVariable String titulo) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualTitulo(titulo));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarLeccion(@RequestBody MLecciones leccion) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(leccion));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarLeccion(@PathVariable String id, @RequestBody MLecciones leccion) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(leccion, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularLeccion(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.anular(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarLeccion(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

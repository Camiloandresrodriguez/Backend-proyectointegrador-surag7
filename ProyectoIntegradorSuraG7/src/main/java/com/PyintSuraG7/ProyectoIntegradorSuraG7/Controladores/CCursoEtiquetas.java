package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCursoEtiquetas;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SCursoEtiquetas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/curso-etiquetas")
public class CCursoEtiquetas {

    @Autowired
    private SCursoEtiquetas servicio;

    public CCursoEtiquetas(SCursoEtiquetas servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarCursoEtiquetas() {
        try {
            return ResponseEntity.ok(this.servicio.consultaGeneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCursoEtiqueta(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualId(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarCursoEtiqueta(@RequestBody MCursoEtiquetas cursoEtiqueta) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(cursoEtiqueta));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCursoEtiqueta(@PathVariable Integer id, @RequestBody MCursoEtiquetas cursoEtiqueta) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(cursoEtiqueta, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCursoEtiqueta(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

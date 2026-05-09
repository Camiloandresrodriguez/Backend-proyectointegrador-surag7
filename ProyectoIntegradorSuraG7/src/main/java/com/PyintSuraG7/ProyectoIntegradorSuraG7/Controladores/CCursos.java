package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCursos;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SCursos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cursos")
public class CCursos {

    @Autowired
    private SCursos servicio;

    public CCursos(SCursos servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarCursos() {
        try {
            return ResponseEntity.ok(this.servicio.consultaGeneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCurso(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualId(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarCurso(@RequestBody MCursos curso) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(curso));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCurso(@PathVariable String id, @RequestBody MCursos curso) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(curso, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCurso(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

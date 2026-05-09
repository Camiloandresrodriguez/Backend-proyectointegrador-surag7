package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MEtiquetas;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SEtiquetas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/etiquetas")
public class CEtiquetas {

    @Autowired
    private SEtiquetas servicio;

    public CEtiquetas(SEtiquetas servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarEtiquetas() {
        try {
            return ResponseEntity.ok(this.servicio.consultaGeneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarEtiqueta(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualId(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> buscarEtiquetasPorNombre(@PathVariable String nombre) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualNombre(nombre));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarEtiqueta(@RequestBody MEtiquetas etiqueta) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(etiqueta));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarEtiqueta(@PathVariable String id, @RequestBody MEtiquetas etiqueta) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(etiqueta, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarEtiqueta(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

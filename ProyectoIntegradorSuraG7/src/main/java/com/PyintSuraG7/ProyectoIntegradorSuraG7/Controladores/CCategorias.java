package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCategorias;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SCategorias;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CCategorias {

    @Autowired
    private SCategorias servicio;

    public CCategorias(SCategorias servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarCategorias() {
        try {
            return ResponseEntity.ok(this.servicio.consultaGeneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCategoria(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualId(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> buscarCategoriasPorNombre(@PathVariable String nombre) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividualNombre(nombre));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarCategoria(@RequestBody MCategorias categoria) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(categoria));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCategoria(@PathVariable String id, @RequestBody MCategorias categoria) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(categoria, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularCategoria(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.anular(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCategoria(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

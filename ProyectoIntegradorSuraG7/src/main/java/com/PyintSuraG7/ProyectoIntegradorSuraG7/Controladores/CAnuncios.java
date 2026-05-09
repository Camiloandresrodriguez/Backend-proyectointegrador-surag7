package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MAnuncios;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SAnuncios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/anuncios")
public class CAnuncios {

    @Autowired
    private SAnuncios servicio;

    public CAnuncios(SAnuncios servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarAnuncios() {
        try {
            return ResponseEntity.ok(this.servicio.consultageneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarAnuncio(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaIndividual(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<?> buscarAnunciosPorTitulo(@PathVariable String titulo) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualtituloanuncio(titulo));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarAnuncio(@RequestBody MAnuncios anuncio) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(anuncio));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarAnuncio(@PathVariable String id, @RequestBody MAnuncios anuncio) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(anuncio, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularAnuncio(@PathVariable String id, @RequestBody Map<String, String> datos) {
        try {
            MAnuncios anuncio = new MAnuncios();
            anuncio.setActivo(datos.get("activo"));
            return ResponseEntity.ok(this.servicio.anular(anuncio, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarAnuncio(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

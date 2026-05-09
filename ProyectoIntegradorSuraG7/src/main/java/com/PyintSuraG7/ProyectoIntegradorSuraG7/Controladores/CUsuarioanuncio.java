package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuarioanuncio;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SUsuarioanuncio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/usuario-anuncios")
public class CUsuarioanuncio {

    @Autowired
    private SUsuarioanuncio servicio;

    public CUsuarioanuncio(SUsuarioanuncio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarUsuarioAnuncios() {
        try {
            return ResponseEntity.ok(this.servicio.consultageneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarUsuarioAnuncio(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualid(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarUsuarioAnuncio(@RequestBody MUsuarioanuncio usuarioAnuncio) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(usuarioAnuncio));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularUsuarioAnuncio(@PathVariable String id, @RequestBody Map<String, String> datos) {
        try {
            MUsuarioanuncio usuarioAnuncio = new MUsuarioanuncio();
            usuarioAnuncio.setLeido(datos.get("leido"));
            return ResponseEntity.ok(this.servicio.anular(usuarioAnuncio, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuarioAnuncio(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

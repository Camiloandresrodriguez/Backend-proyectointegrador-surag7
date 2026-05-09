package com.PyintSuraG7.ProyectoIntegradorSuraG7.Controladores;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MForo;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios.SForo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/foros")
public class CForo {

    @Autowired
    private SForo servicio;

    public CForo(SForo servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<?> listarForos() {
        try {
            return ResponseEntity.ok(this.servicio.consultageneral());
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarForo(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualid(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<?> buscarForosPorTitulo(@PathVariable String titulo) {
        try {
            return ResponseEntity.ok(this.servicio.consultaindividualtitulo(titulo));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarForo(@RequestBody MForo foro) {
        try {
            return ResponseEntity.ok(this.servicio.guardar(foro));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarForo(@PathVariable String id, @RequestBody MForo foro) {
        try {
            return ResponseEntity.ok(this.servicio.modificar(foro, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<?> anularForo(@PathVariable String id, @RequestBody Map<String, String> datos) {
        try {
            MForo foro = new MForo();
            foro.setActivoforo(datos.get("activoforo"));
            return ResponseEntity.ok(this.servicio.anular(foro, id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarForo(@PathVariable String id) {
        try {
            return ResponseEntity.ok(this.servicio.eliminar(id));
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(error.getMessage());
        }
    }
}

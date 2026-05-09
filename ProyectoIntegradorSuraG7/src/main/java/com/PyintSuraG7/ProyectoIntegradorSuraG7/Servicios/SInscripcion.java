package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MInscripcion;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.IInscripcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SInscripcion {
    @Autowired
    IInscripcion iInscripcion;

    public SInscripcion(IInscripcion iInscripcion) {
        this.iInscripcion = iInscripcion;
    }

    public MInscripcion guardar(MInscripcion mInscripcion) throws Exception {
        try {
            return this.iInscripcion.save(mInscripcion);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public List<MInscripcion> consultaGeneral() throws Exception {
        try {
            return this.iInscripcion.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public MInscripcion consultaIndividualId(Long codinscripcion) throws Exception {
        try {
            Optional<MInscripcion> encontrado = this.iInscripcion.findById(codinscripcion);
            if (encontrado.isPresent()) return encontrado.get();
            else throw new Exception("Inscripción no encontrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // El método anular aquí usa el campo "anular" de tu diagrama
    public MInscripcion anular(MInscripcion mInscripcion, Long codinscripcion) throws Exception {
        try {
            Optional<MInscripcion> encontrado = this.iInscripcion.findById(codinscripcion);
            if (encontrado.isPresent()) {
                MInscripcion registro = encontrado.get();
                registro.setAnularinscripcion(mInscripcion.getAnularinscripcion()); // "1" para anulado, "0" para activo por ejemplo
                return this.iInscripcion.save(registro);
            } else throw new Exception("Inscripción no encontrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }// REVISAR INTEGER
}

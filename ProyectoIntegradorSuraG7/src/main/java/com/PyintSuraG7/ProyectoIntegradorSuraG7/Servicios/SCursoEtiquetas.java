package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCursoEtiquetas;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.ICursoEtiquetas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SCursoEtiquetas {

    @Autowired
    ICursoEtiquetas iCursoEtiquetas;

    // Constructor
    public SCursoEtiquetas(ICursoEtiquetas iCursoEtietas) {
        this.iCursoEtiquetas = iCursoEtietas;
    }

    // Guardar
    public MCursoEtiquetas guardar(MCursoEtiquetas mCursoEtiquetas) throws Exception {
        try {
            return this.iCursoEtiquetas.save(mCursoEtiquetas);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MCursoEtiquetas> consultaGeneral() throws Exception {
        try {
            return this.iCursoEtiquetas.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID (consecutivo)
    public MCursoEtiquetas consultaIndividualId(Integer consecutivo) throws Exception {
        try {
            Optional<MCursoEtiquetas> registro = this.iCursoEtiquetas.findById(consecutivo);
            if (registro.isPresent())
                return registro.get();
            else
                throw new Exception("Registro CursoEtiqueta no encontrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar
    public MCursoEtiquetas modificar(MCursoEtiquetas mCursoEtiquetas, Integer consecutivo) throws Exception {
        try {
            Optional<MCursoEtiquetas> registro = this.iCursoEtiquetas.findById(consecutivo);
            if (registro.isPresent()) {
                MCursoEtiquetas nuevo = registro.get();
                nuevo.setmCursos(mCursoEtiquetas.getmCursos());
                nuevo.setmEtiquetas(mCursoEtiquetas.getmEtiquetas());
                return this.iCursoEtiquetas.save(nuevo);
            } else
                throw new Exception("No se puede modificar, registro no existe");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar
    public Boolean eliminar(Integer consecutivo) throws Exception {
        try {
            Optional<MCursoEtiquetas> registro = this.iCursoEtiquetas.findById(consecutivo);
            if (registro.isPresent()) {
                this.iCursoEtiquetas.deleteById(consecutivo);
                return true;
            } else
                throw new Exception("No se puede eliminar, registro no existe");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }

    }

}

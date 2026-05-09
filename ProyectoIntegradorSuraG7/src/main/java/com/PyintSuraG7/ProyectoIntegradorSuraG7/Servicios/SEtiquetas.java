package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MEtiquetas;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.IEtiquetas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SEtiquetas {

    @Autowired
    IEtiquetas iEtiquetas;

    public SEtiquetas(IEtiquetas iEtiquetas) {
        this.iEtiquetas = iEtiquetas;
    }

    public MEtiquetas guardar(MEtiquetas mEtiquetas) throws Exception {
        try {
            return this.iEtiquetas.save(mEtiquetas);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public List<MEtiquetas> consultaGeneral() throws Exception {
        try {
            return this.iEtiquetas.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public MEtiquetas consultaIndividualId(String ideetiqueta) throws Exception {
        try {
            Optional<MEtiquetas> etiqueta = this.iEtiquetas.findById(ideetiqueta);
            if (etiqueta.isPresent())
                return etiqueta.get();
            else
                throw new Exception("Etiqueta no encontrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public List<MEtiquetas> consultaIndividualNombre(String nombreetiqueta) throws Exception {
        try {
            return this.iEtiquetas.findAllByNombreetiqueta(nombreetiqueta);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public MEtiquetas modificar(MEtiquetas mEtiquetas, String ideetiqueta) throws Exception {
        try {
            Optional<MEtiquetas> etiqueta = this.iEtiquetas.findById(ideetiqueta);
            if (etiqueta.isPresent()) {
                MEtiquetas nuevo = etiqueta.get();
                nuevo.setNombreetiqueta(mEtiquetas.getNombreetiqueta());
                return this.iEtiquetas.save(nuevo);
            } else
                throw new Exception("No se puede modificar, etiqueta no registrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public Boolean eliminar(String ideetiqueta) throws Exception {
        try {
            Optional<MEtiquetas> etiqueta = this.iEtiquetas.findById(ideetiqueta);
            if (etiqueta.isPresent()) {
                this.iEtiquetas.deleteById(ideetiqueta);
                return true;
            } else
                throw new Exception("No se puede eliminar, etiqueta no existe");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}




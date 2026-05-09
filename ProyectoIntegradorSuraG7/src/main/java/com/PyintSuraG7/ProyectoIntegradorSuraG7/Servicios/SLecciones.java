package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MLecciones;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.ILecciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SLecciones {

    @Autowired
    ILecciones iLecciones;

    public SLecciones(ILecciones iLecciones) {
        this.iLecciones = iLecciones;
    }

    public MLecciones guardar(MLecciones mLecciones) throws Exception {
        try {
            return this.iLecciones.save(mLecciones);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public List<MLecciones> consultaGeneral() throws Exception {
        try {
            return this.iLecciones.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public MLecciones consultaIndividualId(String ideleccion) throws Exception {
        try {
            Optional<MLecciones> leccion = this.iLecciones.findById(ideleccion);
            if (leccion.isPresent())
                return leccion.get();
            else
                throw new Exception("Lección no encontrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public List<MLecciones> consultaIndividualTitulo(String titulolecciones) throws Exception {
        try {
            return this.iLecciones.findAllByTituloleccion(titulolecciones);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public MLecciones modificar(MLecciones mLecciones, String ideleccion) throws Exception {
        try {
            Optional<MLecciones> leccion = this.iLecciones.findById(ideleccion);
            if (leccion.isPresent()) {
                MLecciones nuevo = leccion.get();
                nuevo.setTituloleccion(mLecciones.getTituloleccion());
                nuevo.setDescripcionleccion(mLecciones.getDescripcionleccion());
                nuevo.setVideoleccion(mLecciones.getVideoleccion());
                nuevo.setDuracionminutosleccion(mLecciones.getDuracionminutosleccion());
                nuevo.setOrdenleccion(mLecciones.getOrdenleccion());
                nuevo.setEstadoleccion(mLecciones.getEstadoleccion());
                nuevo.setmCursos(mLecciones.getmCursos());
                return this.iLecciones.save(nuevo);
            } else
                throw new Exception("No se puede modificar, lección no registrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    public Boolean eliminar(String ideleccion) throws Exception {
        try {
            Optional<MLecciones> leccion = this.iLecciones.findById(ideleccion);
            if (leccion.isPresent()) {
                this.iLecciones.deleteById(ideleccion);
                return true;
            } else
                throw new Exception("No se puede eliminar, lección no existe");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Anular
/*
    public MLecciones anular(MLecciones mLecciones, String ideleccion) throws Exception{
        try {
            Optional<MLecciones> leccionEncontrada= this.iLecciones.findById(ideleccion);
            if (leccionEncontrada.isPresent()){
                MLecciones nuevoRegistro=leccionEncontrada.get();
                if (mLecciones.getEstado().equals("True"))
                    nuevoRegistro.setEstado("True");
                else
                    nuevoRegistro.setEstado("False");
                return this.iLecciones.save(nuevoRegistro);
            }else
                throw new Exception("Leccion no registrada, no se puede anular.");
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }*/

    // Anular lógica
    public MLecciones anular(String ideleccion) throws Exception {

        MLecciones leccion = this.iLecciones.findById(ideleccion)
                .orElseThrow(() -> new Exception("Lección no registrada, no se puede anular."));

        leccion.setEstadoleccion("False"); // Se inactiva directamente

        return this.iLecciones.save(leccion);
    }
}
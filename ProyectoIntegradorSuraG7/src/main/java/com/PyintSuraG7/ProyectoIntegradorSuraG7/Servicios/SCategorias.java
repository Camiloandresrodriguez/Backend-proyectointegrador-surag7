package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCategorias;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.ICategorias;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SCategorias {

    @Autowired
    ICategorias iCategorias;

    // constructor
    public SCategorias(ICategorias iCategorias) {
        this.iCategorias = iCategorias;
    }

    // Guardar
    public MCategorias guardar(MCategorias mCategorias) throws Exception {
        try {
            return this.iCategorias.save(mCategorias);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MCategorias> consultaGeneral() throws Exception {
        try {
            return this.iCategorias.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta por ID
    public MCategorias consultaIndividualId(String idecategoria) throws Exception {
        try {
            Optional<MCategorias> categoria = this.iCategorias.findById(idecategoria);
            if (categoria.isPresent())
                return categoria.get();
            else
                throw new Exception("Categoría no encontrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta por nombre
    public List<MCategorias> consultaIndividualNombre(String nombrecategoria) throws Exception {
        try {
            return this.iCategorias.findByNombrecategoria(nombrecategoria);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar
    public MCategorias modificar(MCategorias mCategorias, String idecategoria) throws Exception {
        try {
            Optional<MCategorias> categoria = this.iCategorias.findById(idecategoria);
            if (categoria.isPresent()) {
                MCategorias nuevo = categoria.get();

                nuevo.setNombrecategoria(mCategorias.getNombrecategoria());
                nuevo.setDescripcion(mCategorias.getDescripcion());
                nuevo.setEstado(mCategorias.getEstado());
                nuevo.setFechacreacion(mCategorias.getFechacreacion()); //IMPORTANTE REVISAR MOMBRE DE VARIABLES
                return this.iCategorias.save(nuevo);
            } else
                throw new Exception("No se puede modificar, categoría no registrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar
    public Boolean eliminar(String idecategoria) throws Exception {
        try {
            Optional<MCategorias> categoria = this.iCategorias.findById(idecategoria);
            if (categoria.isPresent()) {
                this.iCategorias.deleteById(idecategoria);
                return true;
            } else
                throw new Exception("No se puede eliminar, categoría no existe");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Anular
    /*
    public MCategorias anular(MCategorias mCategorias, String idecategoria) throws Exception{
        try {
            Optional<MCategorias> categoriaEncontrada= this.iCategorias.findById(idecategoria);
            if (categoriaEncontrada.isPresent()){
                MCategorias nuevoRegistro=categoriaEncontrada.get();
                if (mCategorias.getEstado().equals("True"))
                    nuevoRegistro.setEstado("True");
                else
                    nuevoRegistro.setEstado("False");
                return this.iCategorias.save(nuevoRegistro);
            }else
                throw new Exception("Categoria no registrada, no se puede anular.");
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }*/

    // Anulación lógica
    public MCategorias anular(String idecategoria) throws Exception {

        MCategorias categoria = this.iCategorias.findById(idecategoria)
                .orElseThrow(() -> new Exception("Categoría no registrada, no se puede anular."));

        categoria.setEstado("False"); // Se inactiva directamente

        return this.iCategorias.save(categoria);
    }
}




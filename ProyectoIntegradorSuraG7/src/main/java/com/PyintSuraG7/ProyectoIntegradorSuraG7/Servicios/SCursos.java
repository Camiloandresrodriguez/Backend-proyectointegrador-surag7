package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCursos;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.ICursos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SCursos {
    @Autowired
    ICursos iCursos;

    // Constructor
    public SCursos(ICursos iCurso) {
        this.iCursos = iCurso;
    }

    // Guardar
    public MCursos guardar(MCursos mCurso) throws Exception {
        try {
            return this.iCursos.save(mCurso);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MCursos> consultaGeneral() throws Exception {
        try {
            return this.iCursos.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID (codcurso)
    public MCursos consultaIndividualId(String idcurso) throws Exception {
        try {
            Optional<MCursos> cursoEncontrado = this.iCursos.findById(idcurso);
            if (cursoEncontrado.isPresent()) {
                return cursoEncontrado.get();
            } else {
                throw new Exception("Curso no encontrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar
    public MCursos modificar(MCursos mCursos, String idcurso) throws Exception {
        try {
            Optional<MCursos> cursoEncontrado = this.iCursos.findById(idcurso);
            if (cursoEncontrado.isPresent()) {
                MCursos nuevoRegistro = cursoEncontrado.get();

                nuevoRegistro.setTitulocurso(mCursos.getTitulocurso());
                nuevoRegistro.setDescripcioncurso(mCursos.getDescripcioncurso());
                nuevoRegistro.setImagencurso(mCursos.getImagencurso());
                nuevoRegistro.setNivelcurso(mCursos.getNivelcurso());
                nuevoRegistro.setDuracioncurso(mCursos.getDuracioncurso());
                nuevoRegistro.setEstadocurso(mCursos.getEstadocurso());
                nuevoRegistro.setFechacreacioncurso(mCursos.getFechacreacioncurso());
                nuevoRegistro.setFechainiciocurso(mCursos.getFechainiciocurso());
                nuevoRegistro.setFechafinalizacioncurso(mCursos.getFechafinalizacioncurso());

                return this.iCursos.save(nuevoRegistro);
            } else {
                throw new Exception("No se puede modificar porque el curso no está registrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar
    public Boolean eliminar(String idcurso) throws Exception {
        try {
            Optional<MCursos> cursoEncontrado = this.iCursos.findById(idcurso);
            if (cursoEncontrado.isPresent()) {
                this.iCursos.deleteById(idcurso);
                return true;
            } else {
                throw new Exception("No se puede eliminar, el curso no existe");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }


}
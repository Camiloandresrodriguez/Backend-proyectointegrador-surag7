package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.ERol;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuario;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SUsuario {

    @Autowired
    IUsuario repo;

    // Constructor
    public SUsuario(IUsuario repo) {
        this.repo = repo;
    }

    // Guardar
    public MUsuario guardar(MUsuario usuario) throws Exception {
        try {
            return this.repo.save(usuario);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    } //Revisar nombre usuario si no interfiere con el usuario de MUSUARIO.

    // Consulta general
    public List<MUsuario> listar() throws Exception {
        try {
            return this.repo.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual ID
    public MUsuario buscar(String id) throws Exception {
        try {
            Optional<MUsuario> usuarioEncontrado = this.repo.findById(id);

            if (usuarioEncontrado.isPresent())
                return usuarioEncontrado.get();
            else
                throw new Exception("Usuario no encontrado");

        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar
    public MUsuario actualizar(String id, MUsuario datos) throws Exception {
        try {

            Optional<MUsuario> usuarioEncontrado = this.repo.findById(id);

            if (usuarioEncontrado.isPresent()) {

                MUsuario usuarioActual = usuarioEncontrado.get();

                usuarioActual.setTipodocumento(datos.getTipodocumento());
                usuarioActual.setUsuario(datos.getUsuario());
                usuarioActual.setNombresusuario(datos.getNombresusuario());
                usuarioActual.setApellidousuario(datos.getApellidousuario());
                usuarioActual.setCorreousuario(datos.getCorreousuario());
                usuarioActual.setTelefonousuario(datos.getTelefonousuario());
                usuarioActual.setDireccionusuario(datos.getDireccionusuario());
                usuarioActual.setFechadenacimientousuario(datos.getFechadenacimientousuario());
                usuarioActual.setCiudadoresidenciausuario(datos.getCiudadoresidenciausuario());
                usuarioActual.setNivelacademico(datos.getNivelacademico());
                usuarioActual.setFecharegistrousuario(datos.getFecharegistrousuario());
                usuarioActual.setActivousuario(datos.getActivousuario());
                usuarioActual.setRol(datos.getRol());

                return this.repo.save(usuarioActual);

            } else
                throw new Exception("Usuario no existe, no se puede modificar");

        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar con rol ADMIN
    public Boolean eliminar(String id, ERol rolSolicitante) throws Exception {

        try {

            if (rolSolicitante != ERol.ADMIN)
                throw new Exception("No tienes permisos para eliminar usuarios");

            Optional<MUsuario> usuarioEncontrado = this.repo.findById(id);

            if (usuarioEncontrado.isPresent()) {

                this.repo.deleteById(id);
                return true;

            } else
                throw new Exception("Usuario no existe, no se puede eliminar");

        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

}
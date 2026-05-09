package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUsuario extends JpaRepository<MUsuario, String> {
    List<MUsuario> findAllByNombresusuario(String nombresusuario);

    Optional<MUsuario> findByCorreousuario(String correousuario);

    boolean existsByCorreousuario(String correousuario);
}

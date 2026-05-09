package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCategorias;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICategorias extends JpaRepository<MCategorias, String > {
    List<MCategorias> findByNombrecategoria(String nombrecategoria);

}

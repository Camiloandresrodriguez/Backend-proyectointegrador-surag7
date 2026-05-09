package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCursoEtiquetas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICursoEtiquetas extends JpaRepository<MCursoEtiquetas, Integer> {

}

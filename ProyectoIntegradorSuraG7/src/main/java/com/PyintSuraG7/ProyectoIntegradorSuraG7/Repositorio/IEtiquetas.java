package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MEtiquetas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEtiquetas extends JpaRepository<MEtiquetas, String> {
    List<MEtiquetas> findAllByNombreetiqueta(String nombreetiqueta);

}

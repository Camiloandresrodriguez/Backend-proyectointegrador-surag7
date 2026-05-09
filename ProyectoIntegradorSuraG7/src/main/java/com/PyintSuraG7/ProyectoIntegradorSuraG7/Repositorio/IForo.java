package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MForo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IForo extends JpaRepository<MForo, String> {
    List<MForo> findAllByTituloforo(String tituloforo);

}

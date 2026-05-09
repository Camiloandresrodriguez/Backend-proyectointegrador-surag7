package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MAnuncios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAnuncios extends JpaRepository <MAnuncios, String> {
    List<MAnuncios> findAllByTituloanuncio(String tituloanuncio);
}

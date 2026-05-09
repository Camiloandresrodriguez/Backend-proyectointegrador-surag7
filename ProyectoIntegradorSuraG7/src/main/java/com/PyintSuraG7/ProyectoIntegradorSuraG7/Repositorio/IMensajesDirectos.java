package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MMensajesDirectos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMensajesDirectos extends JpaRepository<MMensajesDirectos, String> {
    List<MMensajesDirectos> findBytitulomensaje(String titulomensaje);
}

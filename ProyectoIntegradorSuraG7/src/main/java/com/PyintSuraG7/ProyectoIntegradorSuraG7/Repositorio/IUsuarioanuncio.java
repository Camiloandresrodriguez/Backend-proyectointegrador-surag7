package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuarioanuncio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface IUsuarioanuncio extends JpaRepository<MUsuarioanuncio, String> {
    @Query(value = "SELECT a.codanuncio, a.tituloanuncio, a.contenidoanuncio, a.fechapublicacionanuncio, a.ideusuario, " +
            "u.nombreusuario" + "FROM anuncios a INNER JOIN usuario u ON a.ideusuario = c.ideusuario where ideusurio = id",nativeQuery = true)
    List<Map<String, Object>> buscarPorIdeusuario(@Param("id") String id);
}

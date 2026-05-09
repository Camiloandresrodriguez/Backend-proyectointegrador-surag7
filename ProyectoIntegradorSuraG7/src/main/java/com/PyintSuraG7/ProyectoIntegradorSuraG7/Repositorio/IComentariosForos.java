package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MComentariosForos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;

public interface IComentariosForos extends JpaRepository<MComentariosForos, String > {

    @Query(value = "SELECT f.idforo, f.tituloforo, f.descripcionforo, f.fechacreacionforo, f.ideusuario, u.nombreusuario"
            + "FROM foro f INNER JOIN usuario u ON u.ideusuario = u.ideusuario where ideusuario = id",nativeQuery = true)
    List<Map<String, Object>> buscarPorIdeusuario(@Param("id") String id);
}

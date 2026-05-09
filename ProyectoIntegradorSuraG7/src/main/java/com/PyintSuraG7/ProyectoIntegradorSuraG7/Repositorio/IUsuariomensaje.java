package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuariomensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface IUsuariomensaje extends JpaRepository<MUsuariomensaje, String> {
    @Query(value = "SELECT m.codmensaje, m.titulomensaje, m.contenidomensaje, m.fechacreacionmensaje, m.ideusuario, " +
            "u.nombreusuario" + "FROM mensajes m INNER JOIN usuario u ON a.ideusuario = c.ideusuario " +
            "where ideusuario = id",nativeQuery = true)
    List<Map<String, Object>> buscarPorIdeusuario(@Param("id") String id);
}

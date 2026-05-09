package com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MCursos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICursos extends JpaRepository<MCursos, String> {
    List<MCursos> findByTitulocurso(String titulocurso);

    List<MCursos> findByTitulocursoContainingIgnoreCase(String titulocurso);

    @Query("SELECT c FROM MCursos c JOIN c.mCategorias cat WHERE cat.nombrecategoria = :nombrecategoria")
    List<MCursos> buscarCursosPorNombreCategoria(@Param("nombrecategoria") String nombrecategoria);

    @Query("SELECT c FROM MCursos c JOIN c.mCategorias cat WHERE cat.idecategoria = :idecategoria")
    List<MCursos> buscarCursosPorIdCategoria(@Param("idecategoria") String idecategoria);

    @Query("SELECT ce.mCursos FROM MCursoEtiquetas ce JOIN ce.mEtiquetas e WHERE e.nombreetiqueta = :nombreetiqueta")
    List<MCursos> buscarCursosPorEtiqueta(@Param("nombreetiqueta") String nombreetiqueta);
}

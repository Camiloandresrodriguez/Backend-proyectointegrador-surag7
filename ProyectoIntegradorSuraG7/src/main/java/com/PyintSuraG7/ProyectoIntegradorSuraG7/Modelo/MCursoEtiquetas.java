package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Schema(name = "CursoEtiqueta", description = "Entidad que relaciona un curso con una etiqueta.")
@Entity
@Table(name = "cursoetiquetas")
public class MCursoEtiquetas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Consecutivo de la relación curso-etiqueta.", example = "1")
    private Integer consecutivocursoetiqueta;


    @ManyToOne
    @JoinColumn(name = "pkcurso", referencedColumnName = "idecurso")
    MCursos mCursos;

    @ManyToOne
    @JoinColumn(name = "pketiqueta", referencedColumnName = "ideetiqueta")
    MEtiquetas mEtiquetas;

    // Constructores


    public MCursoEtiquetas(MCursos mCursos, MEtiquetas mEtiquetas) {
        this.mCursos = mCursos;
        this.mEtiquetas = mEtiquetas;
    }

    public MCursoEtiquetas() {
    }

// get and set

    public Integer getConsecutivocursoetiqueta() {
        return consecutivocursoetiqueta;
    }

    public void setConsecutivocursoetiqueta(Integer consecutivocursoetiqueta) {
        this.consecutivocursoetiqueta = consecutivocursoetiqueta;
    }

    public MCursos getmCursos() {
        return mCursos;
    }

    public void setmCursos(MCursos mCursos) {
        this.mCursos = mCursos;
    }

    public MEtiquetas getmEtiquetas() {
        return mEtiquetas;
    }

    public void setmEtiquetas(MEtiquetas mEtiquetas) {
        this.mEtiquetas = mEtiquetas;
    }
}

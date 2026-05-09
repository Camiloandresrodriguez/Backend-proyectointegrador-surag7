package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="categorias")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "idecategoria"
)
public class MCategorias {
    @Id
    @Column (length = 11, nullable = false)
    private String idecategoria;
    @Column (length = 100, nullable = false)
    private String nombrecategoria;
    @Column (length = 250, nullable = false)
    private String descripcioncategoria;
    @Column (length = 5, nullable = false)
    private String estadocategoria;
    @Column (length = 10, nullable = false)
    private LocalDate fechacreacioncategoria;

    // Relaciones
    @OneToMany(mappedBy = "mCategorias")
    List<MCursos> mCursos;

// Construcctores


    public MCategorias() {
    }

    public MCategorias(String idecategoria, String nombrecategoria, String descripcioncategoria, String estadocategoria, LocalDate fechacreacioncategoria, List<MCursos> mCursos) {
        this.idecategoria = idecategoria;
        this.nombrecategoria = nombrecategoria;
        this.descripcioncategoria = descripcioncategoria;
        this.estadocategoria = estadocategoria;
        this.fechacreacioncategoria = fechacreacioncategoria;
        this.mCursos = mCursos;
    }

    // get and set


    public String getIdecategoria() {
        return idecategoria;
    }

    public void setIdecategoria(String idecategoria) {
        this.idecategoria = idecategoria;
    }

    public String getNombrecategoria() {
        return nombrecategoria;
    }

    public void setNombrecategoria(String nombrecategoria) {
        this.nombrecategoria = nombrecategoria;
    }

    public String getDescripcion() {
        return descripcioncategoria;
    }

    public void setDescripcion(String descripcioncategoria) {
        this.descripcioncategoria = descripcioncategoria;
    }

    public String getEstado() {
        return estadocategoria;
    }

    public void setEstado(String estadocategoria) {
        this.estadocategoria = estadocategoria;
    }

    public LocalDate getFechacreacion() {
        return fechacreacioncategoria;
    }

    public void setFechacreacion(LocalDate fechacreacioncategoria) {
        this.fechacreacioncategoria = fechacreacioncategoria;
    }

    public List<MCursos> getmCursos() {
        return mCursos;
    }

    public void setmCursos(List<MCursos> mCursos) {
        this.mCursos = mCursos;
    }
}

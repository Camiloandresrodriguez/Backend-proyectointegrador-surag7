package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Schema(name = "Curso", description = "Entidad que representa un curso.")
@Entity
@Table(name = "cursos")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "idecurso"
)
public class MCursos {
    @Id
    @Column(length = 11,nullable = false)
    @Schema(description = "Identificador del curso.", example = "CUR-001")
    private String idecurso;
    @Column(length = 150,nullable = false)
    @Schema(description = "Título del curso.", example = "Fundamentos de Java")
    private String titulocurso;
    @Column (length = 250,nullable = false)
    @Schema(description = "Descripción del curso.", example = "Curso introductorio a Java.")
    private String descripcioncurso;
    @Column(length = 255, nullable = false)
    @Schema(description = "URL de imagen asociada al curso.", example = "https://example.com/curso.jpg")
    private String imagencurso;
    @Column(length = 12,nullable = false)
    @Schema(description = "Nivel del curso.", example = "BASICO")
    private String nivelcurso;
    @Column(length = 11,nullable = false)
    @Schema(description = "Duración del curso.", example = "10h")
    private String duracioncurso;
    @Column(length = 5,nullable = false)
    @Schema(description = "Estado del curso.", example = "ACT")
    private String estadocurso;
    @Column (length = 10,nullable = false)
    @Schema(description = "Fecha de creación del curso.", example = "2026-05-01")
    private LocalDate fechacreacioncurso;
    @Column(length = 10,nullable = false)
    @Schema(description = "Fecha de inicio del curso.", example = "2026-06-01")
    private LocalDate fechainiciocurso;
    @Column(length = 10,nullable = false)
    @Schema(description = "Fecha de finalización del curso.", example = "2026-06-30")
    private  LocalDate fechafinalizacioncurso;

    // relaciones
    @ManyToOne
    @JoinColumn(name = "pkcategoria", referencedColumnName = "idecategoria", nullable = false)
    MCategorias mCategorias;

    // Relaciones
    @OneToMany(mappedBy = "mCursos")
    List<MLecciones> mLecciones;

    // Relaciones
    @OneToMany(mappedBy = "mCursos")
    List<MCursoEtiquetas> mCursoEtiquetas;


    // Constructores


    public MCursos(String idecurso, String titulocurso, String descripcioncurso, String imagencurso, String nivelcurso, String duracioncurso, String estadocurso, LocalDate fechacreacioncurso, LocalDate fechainiciocurso, LocalDate fechafinalizacioncurso, MCategorias mCategorias, List<MLecciones> mLecciones, List<MCursoEtiquetas> mCursoEtiquetas) {
        this.idecurso = idecurso;
        this.titulocurso = titulocurso;
        this.descripcioncurso = descripcioncurso;
        this.imagencurso = imagencurso;
        this.nivelcurso = nivelcurso;
        this.duracioncurso = duracioncurso;
        this.estadocurso = estadocurso;
        this.fechacreacioncurso = fechacreacioncurso;
        this.fechainiciocurso = fechainiciocurso;
        this.fechafinalizacioncurso = fechafinalizacioncurso;
        this.mCategorias = mCategorias;
        this.mLecciones = mLecciones;
        this.mCursoEtiquetas = mCursoEtiquetas;
    }

    public MCursos() {
    }

    // get and set


    public String getIdecurso() {
        return idecurso;
    }

    public void setIdecurso(String idecurso) {
        this.idecurso = idecurso;
    }

    public String getTitulocurso() {
        return titulocurso;
    }

    public void setTitulocurso(String titulocurso) {
        this.titulocurso = titulocurso;
    }

    public String getDescripcioncurso() {
        return descripcioncurso;
    }

    public void setDescripcioncurso(String descripcioncurso) {
        this.descripcioncurso = descripcioncurso;
    }

    public String getImagencurso() {
        return imagencurso;
    }

    public void setImagencurso(String imagencurso) {
        this.imagencurso = imagencurso;
    }

    public String getNivelcurso() {
        return nivelcurso;
    }

    public void setNivelcurso(String nivelcurso) {
        this.nivelcurso = nivelcurso;
    }

    public String getDuracioncurso() {
        return duracioncurso;
    }

    public void setDuracioncurso(String duracioncurso) {
        this.duracioncurso = duracioncurso;
    }

    public String getEstadocurso() {
        return estadocurso;
    }

    public void setEstadocurso(String estadocurso) {
        this.estadocurso = estadocurso;
    }

    public LocalDate getFechacreacioncurso() {
        return fechacreacioncurso;
    }

    public void setFechacreacioncurso(LocalDate fechacreacioncurso) {
        this.fechacreacioncurso = fechacreacioncurso;
    }

    public LocalDate getFechainiciocurso() {
        return fechainiciocurso;
    }

    public void setFechainiciocurso(LocalDate fechainiciocurso) {
        this.fechainiciocurso = fechainiciocurso;
    }

    public LocalDate getFechafinalizacioncurso() {
        return fechafinalizacioncurso;
    }

    public void setFechafinalizacioncurso(LocalDate fechafinalizacioncurso) {
        this.fechafinalizacioncurso = fechafinalizacioncurso;
    }

    public MCategorias getmCategorias() {
        return mCategorias;
    }

    public void setmCategorias(MCategorias mCategorias) {
        this.mCategorias = mCategorias;
    }

    public List<MLecciones> getmLecciones() {
        return mLecciones;
    }

    public void setmLecciones(List<MLecciones> mLecciones) {
        this.mLecciones = mLecciones;
    }

    public List<MCursoEtiquetas> getmCursoEtiquetas() {
        return mCursoEtiquetas;
    }

    public void setmCursoEtiquetas(List<MCursoEtiquetas> mCursoEtiquetas) {
        this.mCursoEtiquetas = mCursoEtiquetas;
    }
}

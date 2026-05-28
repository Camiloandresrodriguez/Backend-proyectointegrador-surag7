package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Schema(name = "Leccion", description = "Entidad que representa una lección perteneciente a un curso.")
@Entity
@Table(name = "lecciones")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "ideleccion"
)
public class MLecciones {
    @Id
    @Column(length = 11, nullable = false)
    @Schema(description = "Identificador de la lección.", example = "LEC-001")
    private String ideleccion;
    @Column(length = 150,nullable = false)
    @Schema(description = "Título de la lección.", example = "Introducción")
    private String tituloleccion;
    @Column(length = 250,nullable = false)
    @Schema(description = "Descripción de la lección.", example = "Conceptos iniciales.")
    private String descripcionleccion;
    @Column(length = 255,nullable = false)
    @Schema(description = "URL del video de la lección.", example = "https://example.com/video.mp4")
    private  String videoleccion;
    @Column(length = 11,nullable = false)
    @Schema(description = "Duración en minutos.", example = "15")
    private String duracionminutosleccion;
    @Column(length = 11,nullable = false)
    @Schema(description = "Orden de la lección dentro del curso.", example = "1")
    private String ordenleccion;
    @Column(length = 5,nullable = false)
    @Schema(description = "Estado de la lección.", example = "ACT")
    private String estadoleccion;


    @ManyToOne
    @JoinColumn(name = "pkcurso", referencedColumnName = "idecurso")
    MCursos mCursos;


    // Construcctores


    public MLecciones(String ideleccion, String tituloleccion, String descripcionleccion, String videoleccion, String duracionminutosleccion, String ordenleccion, String estadoleccion, MCursos mCursos) {
        this.ideleccion = ideleccion;
        this.tituloleccion = tituloleccion;
        this.descripcionleccion = descripcionleccion;
        this.videoleccion = videoleccion;
        this.duracionminutosleccion = duracionminutosleccion;
        this.ordenleccion = ordenleccion;
        this.estadoleccion = estadoleccion;
        this.mCursos = mCursos;
    }

    public MLecciones() {
    }

    // get and set


    public String getIdeleccion() {
        return ideleccion;
    }

    public void setIdeleccion(String ideleccion) {
        this.ideleccion = ideleccion;
    }

    public String getTituloleccion() {
        return tituloleccion;
    }

    public void setTituloleccion(String tituloleccion) {
        this.tituloleccion = tituloleccion;
    }

    public String getDescripcionleccion() {
        return descripcionleccion;
    }

    public void setDescripcionleccion(String descripcionleccion) {
        this.descripcionleccion = descripcionleccion;
    }

    public String getVideoleccion() {
        return videoleccion;
    }

    public void setVideoleccion(String videoleccion) {
        this.videoleccion = videoleccion;
    }

    public String getDuracionminutosleccion() {
        return duracionminutosleccion;
    }

    public void setDuracionminutosleccion(String duracionminutosleccion) {
        this.duracionminutosleccion = duracionminutosleccion;
    }

    public String getOrdenleccion() {
        return ordenleccion;
    }

    public void setOrdenleccion(String ordenleccion) {
        this.ordenleccion = ordenleccion;
    }

    public String getEstadoleccion() {
        return estadoleccion;
    }

    public void setEstadoleccion(String estadoleccion) {
        this.estadoleccion = estadoleccion;
    }

    public MCursos getmCursos() {
        return mCursos;
    }

    public void setmCursos(MCursos mCursos) {
        this.mCursos = mCursos;
    }
}

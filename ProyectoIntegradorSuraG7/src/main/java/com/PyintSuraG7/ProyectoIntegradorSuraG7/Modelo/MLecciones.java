package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

@Entity
@Table(name = "lecciones")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "ideleccion"
)
public class MLecciones {
    @Id
    @Column(length = 11, nullable = false)
    private String ideleccion;
    @Column(length = 150,nullable = false)
    private String tituloleccion;
    @Column(length = 250,nullable = false)
    private String descripcionleccion;
    @Column(length = 255,nullable = false)
    private  String videoleccion;
    @Column(length = 11,nullable = false)
    private String duracionminutosleccion;
    @Column(length = 11,nullable = false)
    private String ordenleccion;
    @Column(length = 5,nullable = false)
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

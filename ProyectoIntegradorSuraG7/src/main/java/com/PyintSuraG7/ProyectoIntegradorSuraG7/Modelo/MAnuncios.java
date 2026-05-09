package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "anuncios")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "codanuncio"

)
public class MAnuncios
{
    @Id
    @Column(length = 20,nullable = false)
    private String codanuncio;

    @Column(length = 70,nullable = false)
    private String tituloanuncio;

    @Column(length = 150,nullable = false)
    private String contenidoanuncio;

    @Column(length = 15,nullable = false)
    private LocalDate fechapublicacionanuncio;

    @Column(length = 10,nullable = false)
    private String activo;

    @ManyToOne
    @JoinColumn(name = "idecliente", referencedColumnName = "ideusuario")
    private MUsuario mUsuario;

    @OneToMany(mappedBy = "mAnuncios")
    private List<MUsuarioanuncio> mUsuarioanuncio;


    //contructor
    public MAnuncios(String codanuncio, String tituloanuncio, String contenidoanuncio, LocalDate fechapublicacionanuncio, String activo, MUsuario mUsuario, List<MUsuarioanuncio> mUsuarioanuncio) {
        this.codanuncio = codanuncio;
        this.tituloanuncio = tituloanuncio;
        this.contenidoanuncio = contenidoanuncio;
        this.fechapublicacionanuncio = fechapublicacionanuncio;
        this.activo = activo;
        this.mUsuario = mUsuario;
        this.mUsuarioanuncio = mUsuarioanuncio;
    }

    //Constructor vacio
    public MAnuncios()
    {
    }

    //Get and Set


    public String getCodanuncio() {
        return codanuncio;
    }

    public void setCodanuncio(String codanuncio) {
        this.codanuncio = codanuncio;
    }

    public String getTitulo() {
        return tituloanuncio;
    }

    public void setTitulo(String tituloanuncio) {
        this.tituloanuncio = tituloanuncio;
    }

    public String getContenido() {
        return contenidoanuncio;
    }

    public void setContenido(String contenidoanuncio) {
        this.contenidoanuncio= contenidoanuncio;
    }

    public LocalDate getFechapublicacion() {
        return fechapublicacionanuncio;
    }

    public void setFechapublicacion(LocalDate fechapublicacionanuncio) {
        this.fechapublicacionanuncio = fechapublicacionanuncio;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public MUsuario getmUsuario() {
        return mUsuario;
    }

    public void setmColaborador(MUsuario mUsuario) {
        this.mUsuario = mUsuario;
    }

    public List<MUsuarioanuncio> getmUsuarioanuncio() {
        return mUsuarioanuncio;
    }

    public void setmColaboradoranuncio(List<MUsuarioanuncio> mUsuarioanuncio) {
        this.mUsuarioanuncio = mUsuarioanuncio;
    }
}

package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Schema(name = "Anuncio", description = "Entidad que representa un anuncio publicado por un usuario.")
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
    @Schema(description = "Código del anuncio.", example = "ANU-0001")
    private String codanuncio;

    @Column(length = 70,nullable = false)
    @Schema(description = "Título del anuncio.", example = "Nuevo curso disponible")
    private String tituloanuncio;

    @Column(length = 150,nullable = false)
    @Schema(description = "Contenido del anuncio.", example = "Inscríbete al nuevo curso de Java.")
    private String contenidoanuncio;

    @Column(length = 15,nullable = false)
    @Schema(description = "Fecha de publicación del anuncio.", example = "2026-05-01")
    private LocalDate fechapublicacionanuncio;

    @Column(length = 10,nullable = false)
    @Schema(description = "Estado del anuncio.", example = "ACTIVO")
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

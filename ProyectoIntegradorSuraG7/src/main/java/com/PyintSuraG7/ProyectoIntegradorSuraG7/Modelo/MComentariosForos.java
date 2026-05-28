package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Schema(name = "ComentarioForo", description = "Entidad que representa un comentario realizado en un foro.")
@Entity
@Table(name = "comentariosforos")

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "idcomentario"
)
public class MComentariosForos
{
    @Id
    @Column(length = 20,nullable = false)
    @Schema(description = "Identificador del comentario.", example = "COM-0001")
    private String idcomentario;

    @Column(length = 250,nullable = false)
    @Schema(description = "Contenido del comentario.", example = "Excelente aporte, gracias.")
    private String contenidocomentarioforos;

    @Column(length = 15, nullable = false)
    @Schema(description = "Fecha de publicación del comentario.", example = "2026-05-20")
    private LocalDate fechapublicaioncomentarioforos;

    @Column(length = 10,nullable = false)
    @Schema(description = "Estado del comentario.", example = "ACTIVO")
    private String activocomentarioforos;

    @ManyToOne
    @JoinColumn(name = "pkusuario", referencedColumnName = "ideusuario")
    private MUsuario mUsuario;

    @ManyToOne
    @JoinColumn(name = "pkforo", referencedColumnName = "idforo")
    private MForo mForo;

    //Constructor


    public MComentariosForos(String idcomentario, String contenidocomentarioforos, LocalDate fechapublicaioncomentarioforos, String activocomentarioforos, MUsuario mUsuario, MForo mForo) {
        this.idcomentario = idcomentario;
        this.contenidocomentarioforos = contenidocomentarioforos;
        this.fechapublicaioncomentarioforos = fechapublicaioncomentarioforos;
        this.activocomentarioforos = activocomentarioforos;
        this.mUsuario = mUsuario;
        this.mForo = mForo;
    }

    //Constructor vacio
    public MComentariosForos()
    {
    }

    //Get and set


    public String getIdcomentario() {
        return idcomentario;
    }

    public void setIdcomentario(String idcomentario) {
        this.idcomentario = idcomentario;
    }

    public String getContenido() {
        return contenidocomentarioforos;
    }

    public void setContenido(String contenidocomentarioforos) {
        this.contenidocomentarioforos = contenidocomentarioforos;
    }

    public LocalDate getFechapublicaion() {
        return fechapublicaioncomentarioforos;
    }

    public void setFechapublicaion(LocalDate fechapublicaioncomentarioforos) {
        this.fechapublicaioncomentarioforos = fechapublicaioncomentarioforos;
    }

    public String getActivo() {
        return activocomentarioforos;
    }

    public void setActivo(String activo) {
        this.activocomentarioforos = activo;
    }

    public MUsuario getmUsuario() {
        return mUsuario;
    }

    public void setmUsuario(MUsuario mUsuario) {
        this.mUsuario = mUsuario;
    }

    public MForo getmForo() {
        return mForo;
    }

    public void setmForo(MForo mForo) {
        this.mForo = mForo;
    }
}

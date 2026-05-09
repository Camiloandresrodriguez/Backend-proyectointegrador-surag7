package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Usuarioanuncio")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "consecutivousuarioanuncio"
)
public class MUsuarioanuncio
{
    @Id
    @Column(length = 20,nullable = false)
    private String consecutivousuarioanuncio;

    @Column(nullable = false)
    private String codanuncio;

    @Column(length = 15, nullable = false)
    private LocalDate fechalectura;

    @Column(length = 10, nullable = false)
    private String leido;

    @ManyToOne
    @JoinColumn(name = "pkusuario", referencedColumnName = "ideusuario")
    private MUsuario mUsuario;

    @ManyToOne
    @JoinColumn(name = "pkanuncios", referencedColumnName = "codanuncio")
    private MAnuncios mAnuncios;

    //Constructor

    public MUsuarioanuncio(String consecutivousuarioanuncio, String codanuncio, LocalDate fechalectura, String leido, MUsuario mUsuario, MAnuncios mAnuncios) {
        this.consecutivousuarioanuncio = consecutivousuarioanuncio;
        this.codanuncio = codanuncio;
        this.fechalectura = fechalectura;
        this.leido = leido;
        this.mUsuario = mUsuario;
        this.mAnuncios = mAnuncios;
    }


    //Constructor vacio

    public MUsuarioanuncio()
    {
    }

    //Get and Set


    public String getConsecutivousuarioanuncio() {
        return consecutivousuarioanuncio;
    }

    public void setConsecutivousuarioanuncio(String consecutivousuarioanuncio) {
        this.consecutivousuarioanuncio = consecutivousuarioanuncio;
    }

    public String getCodanuncio() {
        return codanuncio;
    }

    public void setCodanuncio(String codanuncio) {
        this.codanuncio = codanuncio;
    }

    public LocalDate getFechalectura() {
        return fechalectura;
    }

    public void setFechalectura(LocalDate fechalectura) {
        this.fechalectura = fechalectura;
    }

    public String getLeido() {
        return leido;
    }

    public void setLeido(String leido) {
        this.leido = leido;
    }

    public MUsuario getmUsuario() {
        return mUsuario;
    }

    public void setmUsuario(MUsuario mUsuario) {
        this.mUsuario = mUsuario;
    }

    public MAnuncios getmAnuncios() {
        return mAnuncios;
    }

    public void setmAnuncios(MAnuncios mAnuncios) {
        this.mAnuncios = mAnuncios;
    }
}

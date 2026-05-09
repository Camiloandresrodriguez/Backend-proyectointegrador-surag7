package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "mensajesdirectos")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "codmensaje"
)
public class MMensajesDirectos
{
    @Id
    @Column(length = 20, nullable = false)
    private String codmensaje;

    @Column(length = 70,nullable = false)
    private String titulomensaje;

    @Column(length = 150, nullable = false)
    private String contenidomensaje;

    @Column(length = 15,nullable = false)
    private LocalDate fechacreacionmensaje;

    @Column(length = 10,nullable = false)
    private String activomensaje;

    @ManyToOne
    @JoinColumn(name = "idcolaborador", referencedColumnName = "ideusuario")
    private MUsuario mUsuario;


    //Constructor


    public MMensajesDirectos(String codmensaje, String titulomensaje, String contenidomensaje, LocalDate fechacreacionmensaje, String activomensaje, MUsuario mUsuario) {
        this.codmensaje = codmensaje;
        this.titulomensaje = titulomensaje;
        this.contenidomensaje = contenidomensaje;
        this.fechacreacionmensaje = fechacreacionmensaje;
        this.activomensaje = activomensaje;
        this.mUsuario= mUsuario;
    }

    //Constructor vacio
    public MMensajesDirectos()
    {
    }


    //Get and set


    public String getCodmensaje() {
        return codmensaje;
    }

    public void setCodmensaje(String codmensaje) {
        this.codmensaje = codmensaje;
    }

    public String getTitulomensaje() {
        return titulomensaje;
    }

    public void setTitulomensaje(String titulomensaje) {
        this.titulomensaje = titulomensaje;
    }

    public String getContenidomensaje() {
        return contenidomensaje;
    }

    public void setContenidomensaje(String contenidomensaje) {
        this.contenidomensaje = contenidomensaje;
    }

    public LocalDate getFechacreacionmensaje() {
        return fechacreacionmensaje;
    }

    public void setFechacreacionmensaje(LocalDate fechacreacionmensaje) {
        this.fechacreacionmensaje = fechacreacionmensaje;
    }

    public String getActivomensaje() {
        return activomensaje;
    }

    public void setActivomensaje(String activomensaje) {
        this.activomensaje = activomensaje;
    }

    public MUsuario getmUsuario() {
        return mUsuario;
    }

    public void setmUsuario(MUsuario mUsuario) {
        this.mUsuario = mUsuario;
    }
}


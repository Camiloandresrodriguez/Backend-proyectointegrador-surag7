package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Schema(name = "MensajeDirecto", description = "Entidad que representa un mensaje directo.")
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
    @Schema(description = "Código del mensaje.", example = "MSG-0001")
    private String codmensaje;

    @Column(length = 70,nullable = false)
    @Schema(description = "Título del mensaje.", example = "Bienvenido")
    private String titulomensaje;

    @Column(length = 150, nullable = false)
    @Schema(description = "Contenido del mensaje.", example = "Hola, gracias por registrarte.")
    private String contenidomensaje;

    @Column(length = 15,nullable = false)
    @Schema(description = "Fecha de creación del mensaje.", example = "2026-05-25")
    private LocalDate fechacreacionmensaje;

    @Column(length = 10,nullable = false)
    @Schema(description = "Estado del mensaje.", example = "ACTIVO")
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


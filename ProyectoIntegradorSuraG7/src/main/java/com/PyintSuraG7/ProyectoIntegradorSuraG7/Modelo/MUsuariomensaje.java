package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Schema(name = "UsuarioMensaje", description = "Entidad que registra la relación entre usuario y mensaje directo.")
@Entity
@Table(name = "Usuariomensaje")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "consecutivousuariomensaje"
)
public class MUsuariomensaje
{
    @Id
    @Column(length = 20,nullable = false)
    @Schema(description = "Consecutivo usuario-mensaje.", example = "UM-0001")
    private String consecutivousuariomensaje;

    @Column(nullable = false)
    @Schema(description = "Código del mensaje asociado.", example = "MSG-0001")
    private String codmensaje;

    @Column(length = 15,nullable = false)
    @Schema(description = "Fecha del evento usuario-mensaje.", example = "2026-05-26")
    private LocalDate fechausuariomensaje;

    @Column(length = 10, nullable = false)
    @Schema(description = "Estado del registro usuario-mensaje.", example = "ACTIVO")
    private String activousuariomensaje;

    @ManyToOne
    @JoinColumn(name = "pkusuario", referencedColumnName = "ideusuario")
    private MUsuario mUsuario;

    //Constructor

    public MUsuariomensaje(String consecutivousuariomensaje, String codmensaje, LocalDate fechausuariomensaje, String activousuariomensaje, MUsuario mUsuario) {
        this.consecutivousuariomensaje = consecutivousuariomensaje;
        this.codmensaje = codmensaje;
        this.fechausuariomensaje = fechausuariomensaje;
        this.activousuariomensaje = activousuariomensaje;
        this.mUsuario = mUsuario;
    }


    //Cosntructor vacio

    public MUsuariomensaje()
    {
    }

    //Get and set


    public String getConsecutivousuariomensaje() {
        return consecutivousuariomensaje;
    }

    public void setConsecutivousuariomensaje(String consecutivousuariomensaje) {
        this.consecutivousuariomensaje = consecutivousuariomensaje;
    }

    public String getCodmensaje() {
        return codmensaje;
    }

    public void setCodmensaje(String codmensaje) {
        this.codmensaje = codmensaje;
    }

    public LocalDate getFechausuariomensaje() {
        return fechausuariomensaje;
    }

    public void setFechausuariomensaje(LocalDate fechausuariomensaje) {
        this.fechausuariomensaje = fechausuariomensaje;
    }

    public String getActivousuariomensaje() {
        return activousuariomensaje;
    }

    public void setActivousuariomensaje(String activousuariomensaje) {
        this.activousuariomensaje = activousuariomensaje;
    }

    public MUsuario getmUsuario() {
        return mUsuario;
    }

    public void setmUsuario(MUsuario mUsuario) {
        this.mUsuario = mUsuario;
    }
}

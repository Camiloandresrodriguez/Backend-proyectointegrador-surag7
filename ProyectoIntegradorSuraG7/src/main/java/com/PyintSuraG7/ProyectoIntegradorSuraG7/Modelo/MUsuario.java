package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "ideusuario")
public class MUsuario
{
    @Id
    @Column(length = 16, nullable = false)
    private String ideusuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ETipoDocumento tipodocumento;

    @Column(length = 15,nullable = false)
    private String usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ERol rol;

    @Column(length = 70, nullable = false)
    private String nombresusuario;

    @Column(length = 70, nullable = false)
    private String apellidousuario;

    @Column(length = 70, nullable = false)
    private String correousuario;

    @Column(length = 15)
    private String telefonousuario;

    @Column(length = 150)
    private String direccionusuario;

    @Column (nullable = false)
    private LocalDate fechadenacimientousuario;

    @Column (length = 80,nullable = false)
    private String ciudadoresidenciausuario;

    @Column (nullable = false)
    private String nivelacademico;

    @Column(length = 255, nullable = false)
    private String contrasena;

    @Column(nullable = false)
    private LocalDate fecharegistrousuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EActivo activousuario;

    //Constructor vacío
    public MUsuario() {
    }



    //Constructor completo
    public MUsuario(String ideusuario, ERol rol,
                    String usuario, String nombresusuario, String apellidousuario, String correousuario,
                    String telefonousuario, String direccionusuario,
                    LocalDate fechadenacimientousuario,
                    String ciudadoresidenciausuario,String nivelacademico,
                    String contrasena, LocalDate fecharegistrousuario, EActivo activousuario, ETipoDocumento tipoDocumento ) {
        this.ideusuario = ideusuario;
        this.tipodocumento = tipoDocumento;
        this.rol = rol;
        this.fechadenacimientousuario = fechadenacimientousuario;
        this.ciudadoresidenciausuario = ciudadoresidenciausuario;
        this.nivelacademico = nivelacademico;
        this.usuario = usuario;
        this.nombresusuario = nombresusuario;
        this.apellidousuario = apellidousuario;
        this.correousuario = correousuario;
        this.telefonousuario = telefonousuario;
        this.direccionusuario = direccionusuario;
        this.contrasena = contrasena;
        this.fecharegistrousuario = fecharegistrousuario;
        this.activousuario = activousuario;

    }

    // GETTERS Y SETTERS

    public String getIdeusuario() {
        return ideusuario;
    }

    public void setIdeusuario(String ideusuario) {
        this.ideusuario = ideusuario;
    }

    public ETipoDocumento getTipodocumento() {
        return tipodocumento;
    }

    public void setTipodocumento(ETipoDocumento tipodocumento) {
        this.tipodocumento = tipodocumento;
    }

    public ERol getRol() {
        return rol;
    }
    public void setRol(ERol rol) {
        this.rol = rol;
    }


    public String getNombresusuario() {
        return nombresusuario;
    }

    public void setNombresusuario(String nombresusuario) {
        this.nombresusuario = nombresusuario;
    }

    public String getApellidousuario() {
        return apellidousuario;
    }

    public void setApellidousuario(String apellidousuario) {
        this.apellidousuario = apellidousuario;
    }

    public String getCorreousuario() {
        return correousuario;
    }

    public void setCorreousuario(String correousuario) {
        this.correousuario = correousuario;
    }

    public String getTelefonousuario() {
        return telefonousuario;
    }

    public void setTelefonousuario(String telefonousuario) {
        this.telefonousuario = telefonousuario;
    }

    public String getDireccionusuario() {
        return direccionusuario;
    }

    public void setDireccionusuario(String direccionusuario) {
        this.direccionusuario = direccionusuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public LocalDate getFecharegistrousuario() {
        return fecharegistrousuario;
    }

    public void setFecharegistrousuario(LocalDate fecharegistrousuario) {
        this.fecharegistrousuario = fecharegistrousuario;
    }

    public EActivo getActivousuario() {
        return activousuario;
    }

    public void setActivousuario(EActivo activousuario) {
        this.activousuario = activousuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDate getFechadenacimientousuario() {
        return fechadenacimientousuario;
    }

    public void setFechadenacimientousuario(LocalDate fechadenacimientousuario) {
        this.fechadenacimientousuario = fechadenacimientousuario;
    }

    public String getCiudadoresidenciausuario() {
        return ciudadoresidenciausuario;
    }

    public void setCiudadoresidenciausuario(String ciudadoresidenciausuario) {
        this.ciudadoresidenciausuario = ciudadoresidenciausuario;
    }

    public String getNivelacademico() {
        return nivelacademico;
    }

    public void setNivelacademico(String nivelacademico) {
        this.nivelacademico = nivelacademico;
    }
}

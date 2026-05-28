package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.time.LocalDate;

@Schema(name = "Usuario", description = "Entidad que representa un usuario del sistema.")
@Entity
@Table(name = "usuarios")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "ideusuario")
public class MUsuario
{
    @Id
    @Column(length = 16, nullable = false)
    @Schema(description = "Identificador del usuario.", example = "1000123456789012")
    private String ideusuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "Tipo de documento del usuario.", example = "CC")
    private ETipoDocumento tipodocumento;

    @Column(length = 15,nullable = false)
    @Schema(description = "Nombre de usuario para inicio de sesión.", example = "jzapata")
    private String usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "Rol del usuario.", example = "CLIENTE")
    private ERol rol;

    @Column(length = 70, nullable = false)
    @Schema(description = "Nombres del usuario.", example = "Jaime")
    private String nombresusuario;

    @Column(length = 70, nullable = false)
    @Schema(description = "Apellidos del usuario.", example = "Zapata")
    private String apellidousuario;

    @Column(length = 70, nullable = false)
    @Schema(description = "Correo electrónico del usuario.", example = "jaime@example.com")
    private String correousuario;

    @Column(length = 15)
    @Schema(description = "Teléfono del usuario.", example = "3001234567")
    private String telefonousuario;

    @Column(length = 150)
    @Schema(description = "Dirección de residencia del usuario.", example = "Calle 123 #45-67")
    private String direccionusuario;

    @Column (nullable = false)
    @Schema(description = "Fecha de nacimiento del usuario.", example = "2000-01-31")
    private LocalDate fechadenacimientousuario;

    @Column (length = 80,nullable = false)
    @Schema(description = "Ciudad de residencia del usuario.", example = "Bogotá")
    private String ciudadoresidenciausuario;

    @Column (nullable = false)
    @Schema(description = "Nivel académico del usuario.", example = "Universitario")
    private String nivelacademico;

    @Column(length = 255, nullable = false)
    @Schema(description = "Contraseña del usuario (solo para envío en requests).", accessMode = Schema.AccessMode.WRITE_ONLY)
    private String contrasena;

    @Column(nullable = false)
    @Schema(description = "Fecha de registro del usuario.", example = "2026-01-15")
    private LocalDate fecharegistrousuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "Estado de activación del usuario.", example = "ACTIVO")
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

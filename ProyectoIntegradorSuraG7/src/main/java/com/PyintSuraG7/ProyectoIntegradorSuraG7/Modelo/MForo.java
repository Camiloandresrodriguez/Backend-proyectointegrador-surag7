package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "idforo"
)
public class MForo {
    @Id
    @Column(length = 20, nullable = false)
    private String idforo;

    @Column(length = 70, nullable = false)
    private String tituloforo;

    @Column(length = 150, nullable = false)
    private String descripcionforo;

    @Column(length = 15, nullable = false)
    private LocalDate fechacreacionforo;

    @Column(length = 10, nullable = false)
    private String activoforo;

    @ManyToOne
    @JoinColumn(name = "idecliente", referencedColumnName = "ideusuario")
    private MUsuario mUsuario;

    @OneToMany(mappedBy = "mForo")
    private List<MComentariosForos> mComentariosForos;


    //Constructor


    public MForo(String idforo, String tituloforo, String descripcionforo, LocalDate fechacreacionforo, String activoforo, MUsuario mUsuario, List<MComentariosForos> mComentariosForos) {
        this.idforo = idforo;
        this.tituloforo = tituloforo;
        this.descripcionforo = descripcionforo;
        this.fechacreacionforo = fechacreacionforo;
        this.activoforo = activoforo;
        this.mUsuario = mUsuario;
        this.mComentariosForos = mComentariosForos;
    }

    //Constructor vacio
    public MForo() {
    }

    //Get and set


    public String getIdforo() {
        return idforo;
    }

    public void setIdforo(String idforo) {
        this.idforo = idforo;
    }

    public String getTituloforo() {
        return tituloforo;
    }

    public void setTituloforo(String tituloforo) {
        this.tituloforo = tituloforo;
    }

    public String getDescripcionforo() {
        return descripcionforo;
    }

    public void setDescripcionforo(String descripcionforo) {
        this.descripcionforo = descripcionforo;
    }

    public LocalDate getFechacreacionforo() {
        return fechacreacionforo;
    }

    public void setFechacreacionforo(LocalDate fechacreacionforo) {
        this.fechacreacionforo = fechacreacionforo;
    }

    public String getActivoforo() {
        return activoforo;
    }

    public void setActivoforo(String activoforo) {
        this.activoforo = activoforo;
    }

    public MUsuario getmUsuario() {
        return mUsuario;
    }

    public void setmUsuario(MUsuario mUsuario) {
        this.mUsuario = mUsuario;
    }

    public List<MComentariosForos> getmComentariosForos() {
        return mComentariosForos;
    }

    public void setmComentariosForos(List<MComentariosForos> mComentariosForos) {
        this.mComentariosForos = mComentariosForos;
    }
}



package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "inscripcion")
public class MInscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codinscripcion;

    @Column(length = 5)
    private String anularinscripcion;

    // Relaciones
    @ManyToOne
    @JoinColumn(name = "pkusuario", referencedColumnName = "ideusuario")
    MUsuario mUsuario;

    @ManyToOne
    @JoinColumn(name = "pkcursos", referencedColumnName = "idecurso")
    MCursos mCursos;

    // Constructores
    public MInscripcion() {
    }

    public MInscripcion(Long codinscripcion, String anularinscripcion, MUsuario mUsuario, MCursos mCursos) {
        this.codinscripcion = codinscripcion;
        this.anularinscripcion = anularinscripcion;
        this.mUsuario = mUsuario;
        this.mCursos = mCursos;
    }

    // Encapsulamiento
    public Long getCodinscripcion() { return codinscripcion; }
    public void setCodinscripcion(Long codinscripcion) { this.codinscripcion = codinscripcion; }

    public String getAnularinscripcion() { return anularinscripcion; }
    public void setAnularinscripcion(String anularinscripcion) { this.anularinscripcion = anularinscripcion; }

    public MUsuario getmUsuario() { return mUsuario; }
    public void setmUsuario(MUsuario mUsuario) { this.mUsuario = mUsuario; }

    public MCursos getmCursos() { return mCursos; }
    public void setmCursos(MCursos mCursos) { this.mCursos = mCursos; }
}

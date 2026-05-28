package com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.util.List;

@Schema(name = "Etiqueta", description = "Entidad que representa una etiqueta para clasificar cursos.")
@Entity
@Table(name = "etiquetas")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "ideetiqueta"
)
public class MEtiquetas {
    @Id
    @Column(length = 11, nullable = false)
    @Schema(description = "Identificador de la etiqueta.", example = "ETQ-001")
    private String ideetiqueta;
    @Column(length = 100, nullable = false)
    @Schema(description = "Nombre de la etiqueta.", example = "Backend")
    private String nombreetiqueta;

    //Relaciones
    @OneToMany(mappedBy = "mEtiquetas")
    List<MCursoEtiquetas> mCursoEtiquetas;

// Constructores


    public MEtiquetas() {
    }

    public MEtiquetas(String ideetiqueta, String nombreetiqueta, List<MCursoEtiquetas> mCursoEtiquetas) {
        this.ideetiqueta = ideetiqueta;
        this.nombreetiqueta = nombreetiqueta;
        this.mCursoEtiquetas = mCursoEtiquetas;
    }

    // get and set


    public String getIdeetiqueta() {
        return ideetiqueta;
    }

    public void setIdeetiqueta(String ideetiqueta) {
        this.ideetiqueta = ideetiqueta;
    }

    public String getNombreetiqueta() {
        return nombreetiqueta;
    }

    public void setNombreetiqueta(String nombreetiqueta) {
        this.nombreetiqueta = nombreetiqueta;
    }

    public List<MCursoEtiquetas> getmCursoEtiquetas() {
        return mCursoEtiquetas;
    }

    public void setmCursoEtiquetas(List<MCursoEtiquetas> mCursoEtiquetas) {
        this.mCursoEtiquetas = mCursoEtiquetas;
    }
}

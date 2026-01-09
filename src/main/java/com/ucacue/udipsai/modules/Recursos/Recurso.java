package com.ucacue.udipsai.modules.Recursos;
import jakarta.persistence.*;
import lombok.Data;

@Data // Lombok genera getters y setters
@Entity
@Table(name = "recursos")
public class Recurso {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; // Título del recurso

    @Column(length = 1000)
    private String descripcion;

    private String tipo; // Ejemplo: "TEST" o "JUEGO"

    // Campos para el manejo de archivos
    private String archivoNombre; // Nombre original visual (ej: "mi-test.pdf")
    private String archivoUrl;    // Nombre físico en disco (ej: "uuid-mi-test.pdf")

    private Boolean activo = true;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getArchivoNombre() {
        return archivoNombre;
    }

    public void setArchivoNombre(String archivoNombre) {
        this.archivoNombre = archivoNombre;
    }

    public String getArchivoUrl() {
        return archivoUrl;
    }

    public void setArchivoUrl(String archivoUrl) {
        this.archivoUrl = archivoUrl;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}

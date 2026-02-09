/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author jordi
 */
public class Articulo {
    
    private String titulo;
    private String autores;
    private String fechaPublicacion;
    private String fuente;
    private String revista;
    private String resumen;
    private String palabrasClave;
    private int cadenaBusqueda;

    public Articulo(String titulo, String autores, String fechaPublicacion, String fuente, String revista, String resumen, String palabrasClave, int cadenaBusqueda) {
        this.titulo = titulo;
        this.autores = autores;
        this.fechaPublicacion = fechaPublicacion;
        this.fuente = fuente;
        this.revista = revista;
        this.resumen = resumen;
        this.palabrasClave = palabrasClave;
        this.cadenaBusqueda = cadenaBusqueda;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutores() {
        return autores;
    }

    public void setAutores(String autores) {
        this.autores = autores;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public String getRevista() {
        return revista;
    }

    public void setRevista(String revista) {
        this.revista = revista;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public String getPalabrasClave() {
        return palabrasClave;
    }

    public void setPalabrasClave(String palabrasClave) {
        this.palabrasClave = palabrasClave;
    }

    public int getCadenaBusqueda() {
        return cadenaBusqueda;
    }

    public void setCadenaBusqueda(int cadenaBusqueda) {
        this.cadenaBusqueda = cadenaBusqueda;
    }
    
    
}

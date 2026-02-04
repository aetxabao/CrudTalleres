package edu.masanz.da.ct.dto;

import java.util.Objects;

public class Taller {

    private String titulo;
    private String descripcion;
    private double precio;
    private String fecha;
    private String hora;
    private int aforo;

    public Taller() {
        this("SIN_TITULO", "SIN_DESCRIPCION", 0.0, "0000-00-00", "00:00", 0);
    }

    public Taller(String titulo, String descripcion, double precio, String fecha, String hora, int aforo) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.precio = precio;
        this.fecha = fecha;
        this.hora = hora;
        this.aforo = aforo;
    }
    
    // region getters and setters

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public int getAforo() {
        return aforo;
    }

    public void setAforo(int aforo) {
        this.aforo = aforo;
    }

    // endregion
    
    @Override
    public boolean equals(Object other) {
        if (other == null || getClass() != other.getClass()) return false;
        Taller otroTaller = (Taller) other;
        return this.titulo.equalsIgnoreCase(otroTaller.titulo) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo.toLowerCase());
    }

    @Override
    public String toString() {
        return 
                "Título = '" + titulo + '\'' + '\n' +
                "Descripción = '" + descripcion + '\'' + '\n' +
                "Precio = " + precio + '\n' +
                "Fecha = '" + fecha + '\'' + '\n' +
                "Hora = '" + hora + '\'' + '\n' +
                "Aforo = " + aforo + '\n';
    }

}

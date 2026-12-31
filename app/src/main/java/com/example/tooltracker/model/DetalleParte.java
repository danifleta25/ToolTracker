package com.example.tooltracker.model;

public class DetalleParte {

    private int idDetalle;
    private int idParte;
    private int IdHerramienta;
    private int cantidadRetirada;
    private String estadoRetorno; // Devuelta, averiada, no devuelta
    private String incidencia;

    public DetalleParte() {
    }

    public DetalleParte(int idDetalle, int idParte, int idHerramienta, int cantidadRetirada, String estadoRetorno, String incidencia) {
        this.idDetalle = idDetalle;
        this.idParte = idParte;
        IdHerramienta = idHerramienta;
        this.cantidadRetirada = cantidadRetirada;
        this.estadoRetorno = estadoRetorno;
        this.incidencia = incidencia;
    }

    public DetalleParte(int idParte, int idHerramienta, int cantidadRetirada, String estadoRetorno, String incidencia) {
        this.idParte = idParte;
        IdHerramienta = idHerramienta;
        this.cantidadRetirada = cantidadRetirada;
        this.estadoRetorno = estadoRetorno;
        this.incidencia = incidencia;
    }

    public void marcarEstadoRetorno(String estado) {
        this.estadoRetorno = estado;
    }

    // Getters y Setters


    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdParte() {
        return idParte;
    }

    public void setIdParte(int idParte) {
        this.idParte = idParte;
    }

    public int getIdHerramienta() {
        return IdHerramienta;
    }

    public void setIdHerramienta(int idHerramienta) {
        IdHerramienta = idHerramienta;
    }

    public int getCantidadRetirada() {
        return cantidadRetirada;
    }

    public void setCantidadRetirada(int cantidadRetirada) {
        this.cantidadRetirada = cantidadRetirada;
    }

    public String getEstadoRetorno() {
        return estadoRetorno;
    }

    public void setEstadoRetorno(String estadoRetorno) {
        this.estadoRetorno = estadoRetorno;
    }

    public String getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(String incidencia) {
        this.incidencia = incidencia;
    }
}

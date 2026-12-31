package com.example.tooltracker.model;

public class ParteDiario {

    private int idParte;
    private int idJefeEquipo;
    private String fecha;
    private String estado; // Abierto | Cerrado
    private String observaciones;


    public ParteDiario() {
    }

    public ParteDiario(int idParte, int idJefeEquipo, String fecha, String estado, String observaciones) {
        this.idParte = idParte;
        this.idJefeEquipo = idJefeEquipo;
        this.fecha = fecha;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public ParteDiario(int idJefeEquipo, String fecha, String estado, String observaciones) {
        this.idJefeEquipo = idJefeEquipo;
        this.fecha = fecha;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public boolean abrirParte() {
        this.estado = "Abierto";
        return true;
    }
    public boolean cerrarParte() {
        this.estado = "Cerrado";
        return true;
    }

    //Getters y Setters


    public int getIdParte() {
        return idParte;
    }

    public void setIdParte(int idParte) {
        this.idParte = idParte;
    }

    public int getIdJefeEquipo() {
        return idJefeEquipo;
    }

    public void setIdJefeEquipo(int idJefeEquipo) {
        this.idJefeEquipo = idJefeEquipo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}

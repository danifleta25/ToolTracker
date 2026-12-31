package com.example.tooltracker.model;

public class Herramienta {

    private int idHerramienta;
    private String nombre;
    private String categoria;
    private int stockTotal;
    private int stockDisponible;
    private String estado; // Operativa, en reparacion, etc...


    public Herramienta() {
    }

    public Herramienta(int idHerramienta, String nombre, String categoria, int stockTotal, int stockDisponible, String estado) {
        this.idHerramienta = idHerramienta;
        this.nombre = nombre;
        this.categoria = categoria;
        this.stockTotal = stockTotal;
        this.stockDisponible = stockDisponible;
        this.estado = estado;
    }

    public Herramienta(String nombre, String categoria, int stockTotal, int stockDisponible, String estado) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.stockTotal = stockTotal;
        this.stockDisponible = stockDisponible;
        this.estado = estado;
    }


    public boolean hayStockDisponible(int cantidad) {
        return cantidad > 0 && stockDisponible >= cantidad;
    }

    public void actualizarStock(int nuevoStockDisponible) {
        this.stockDisponible = nuevoStockDisponible;
    }

    public int getIdHerramienta() {
        return idHerramienta;
    }

    public void setIdHerramienta(int idHerramienta) {
        this.idHerramienta = idHerramienta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getStockTotal() {
        return stockTotal;
    }

    public void setStockTotal(int stockTotal) {
        this.stockTotal = stockTotal;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    @Override
    public String toString() {
        return nombre + " | Disp - " + stockDisponible + "/" + stockTotal + "/" + estado;
    }



}

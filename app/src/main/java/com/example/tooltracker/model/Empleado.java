package com.example.tooltracker.model;

public class Empleado {

    private int idEmpleado;
    private String dni;
    private String nombre;
    private String apellidos;
    private String rol; // Encargado, Jefe de Equipo u Operario
    private String usuario;
    private String password;


    public Empleado() {
    }

    // Contructor lector de SQLite (ya tiene ID)
    public Empleado(int idEmpleado, String dni, String nombre, String apellidos, String rol, String usuario, String password) {
        this.idEmpleado = idEmpleado;
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.rol = rol;
        this.usuario = usuario;
        this.password = password;
    }

    // Alta de encargado o jefe de equipo (con credenciales)
    public Empleado(String dni, String nombre, String apellidos, String rol, String usuario, String password) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.rol = rol;
        this.usuario = usuario;
        this.password = password;
    }

    // Alta de operario (sin credenciales ni ID)
    public Empleado(String dni, String nombre, String apellidos, String rol) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.rol = rol;
        this.usuario = null;
        this.password = null;
    }



    public boolean validarCredenciales(String user, String pass){
        return tieneAccesoLogin()
                && this.usuario != null
                && this.password != null
                && this.usuario.equals(user)
                && this.password.equals(pass);
    }

    public boolean tieneAccesoLogin() {
        return "Encargado".equalsIgnoreCase(this.rol) ||
                "Jefe de Equipo".equalsIgnoreCase(this.rol);
    }


    // Getters y Setters
    public int getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(int idEmpleado) { this.idEmpleado = idEmpleado; }

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() {return apellidos;}
    public void setApellidos(String apellidos) {this.apellidos = apellidos;}

    public String getRol() {return rol;}

    public void setRol(String rol) {this.rol = rol;}

    public String getUsuario() {return usuario;}

    public void setUsuario(String usuario) {this.usuario = usuario;}

    public String getPassword() {return password;}

    public void setPassword(String password) {this.password = password;}


    @Override
    public String toString() {
        return dni + " - " + nombre + " - " + apellidos + " - " + rol;
    }

}

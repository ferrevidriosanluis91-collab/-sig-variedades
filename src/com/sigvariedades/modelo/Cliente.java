package com.sigvariedades.modelo;

/**
 * Clase Cliente
 * Representa la entidad Cliente del sistema SIG Variedades.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class Cliente {

    private int    idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String direccion;
    private String fechaRegistro;

    public Cliente() {}

    public Cliente(int idCliente, String nombre, String apellido,
                   String telefono, String correo, String direccion) {
        this.idCliente  = idCliente;
        this.nombre     = nombre;
        this.apellido   = apellido;
        this.telefono   = telefono;
        this.correo     = correo;
        this.direccion  = direccion;
    }

    // Getters y Setters
    public int    getIdCliente()   { return idCliente; }
    public void   setIdCliente(int idCliente)     { this.idCliente = idCliente; }

    public String getNombre()      { return nombre; }
    public void   setNombre(String nombre)        { this.nombre = nombre; }

    public String getApellido()    { return apellido; }
    public void   setApellido(String apellido)    { this.apellido = apellido; }

    public String getTelefono()    { return telefono; }
    public void   setTelefono(String telefono)    { this.telefono = telefono; }

    public String getCorreo()      { return correo; }
    public void   setCorreo(String correo)        { this.correo = correo; }

    public String getDireccion()   { return direccion; }
    public void   setDireccion(String direccion)  { this.direccion = direccion; }

    public String getFechaRegistro()              { return fechaRegistro; }
    public void   setFechaRegistro(String fecha)  { this.fechaRegistro = fecha; }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}

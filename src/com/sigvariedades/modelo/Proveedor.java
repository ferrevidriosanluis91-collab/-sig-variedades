package com.sigvariedades.modelo;

/**
 * Clase Proveedor
 * Representa la entidad Proveedor del sistema SIG Variedades.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class Proveedor {

    private int    idProveedor;
    private String nombre;
    private String contacto;
    private String telefono;
    private String correo;
    private String direccion;

    public Proveedor() {}

    public Proveedor(int idProveedor, String nombre, String contacto,
                     String telefono, String correo, String direccion) {
        this.idProveedor = idProveedor;
        this.nombre      = nombre;
        this.contacto    = contacto;
        this.telefono    = telefono;
        this.correo      = correo;
        this.direccion   = direccion;
    }

    public int    getIdProveedor()  { return idProveedor; }
    public void   setIdProveedor(int idProveedor)     { this.idProveedor = idProveedor; }

    public String getNombre()       { return nombre; }
    public void   setNombre(String nombre)            { this.nombre = nombre; }

    public String getContacto()     { return contacto; }
    public void   setContacto(String contacto)        { this.contacto = contacto; }

    public String getTelefono()     { return telefono; }
    public void   setTelefono(String telefono)        { this.telefono = telefono; }

    public String getCorreo()       { return correo; }
    public void   setCorreo(String correo)            { this.correo = correo; }

    public String getDireccion()    { return direccion; }
    public void   setDireccion(String direccion)      { this.direccion = direccion; }

    @Override
    public String toString() { return nombre; }
}

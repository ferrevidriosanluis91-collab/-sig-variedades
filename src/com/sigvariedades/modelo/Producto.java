package com.sigvariedades.modelo;

/**
 * Clase Producto
 * Representa la entidad Producto del sistema SIG Variedades.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class Producto {

    private int    idProducto;
    private String nombre;
    private String descripcion;
    private double precioCompra;
    private double precioVenta;
    private int    idProveedor;
    private String nombreProveedor;

    public Producto() {}

    public Producto(int idProducto, String nombre, String descripcion,
                    double precioCompra, double precioVenta, int idProveedor) {
        this.idProducto  = idProducto;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.precioCompra = precioCompra;
        this.precioVenta  = precioVenta;
        this.idProveedor  = idProveedor;
    }

    public int    getIdProducto()    { return idProducto; }
    public void   setIdProducto(int idProducto)         { this.idProducto = idProducto; }

    public String getNombre()        { return nombre; }
    public void   setNombre(String nombre)              { this.nombre = nombre; }

    public String getDescripcion()   { return descripcion; }
    public void   setDescripcion(String descripcion)    { this.descripcion = descripcion; }

    public double getPrecioCompra()  { return precioCompra; }
    public void   setPrecioCompra(double precioCompra)  { this.precioCompra = precioCompra; }

    public double getPrecioVenta()   { return precioVenta; }
    public void   setPrecioVenta(double precioVenta)    { this.precioVenta = precioVenta; }

    public int    getIdProveedor()   { return idProveedor; }
    public void   setIdProveedor(int idProveedor)       { this.idProveedor = idProveedor; }

    public String getNombreProveedor()                  { return nombreProveedor; }
    public void   setNombreProveedor(String nombre)     { this.nombreProveedor = nombre; }

    @Override
    public String toString() { return nombre; }
}

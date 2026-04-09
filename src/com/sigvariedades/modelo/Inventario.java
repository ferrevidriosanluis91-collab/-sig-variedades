package com.sigvariedades.modelo;

/**
 * Clase Inventario
 * Representa el stock de un producto en el sistema.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class Inventario {

    private int    idInventario;
    private int    idProducto;
    private String nombreProducto;
    private int    cantidad;
    private int    stockMinimo;
    private String ultimaActualizacion;

    public Inventario() {}

    public Inventario(int idInventario, int idProducto, int cantidad, int stockMinimo) {
        this.idInventario = idInventario;
        this.idProducto   = idProducto;
        this.cantidad     = cantidad;
        this.stockMinimo  = stockMinimo;
    }

    public int    getIdInventario()   { return idInventario; }
    public void   setIdInventario(int v)              { this.idInventario = v; }

    public int    getIdProducto()     { return idProducto; }
    public void   setIdProducto(int v)                { this.idProducto = v; }

    public String getNombreProducto() { return nombreProducto; }
    public void   setNombreProducto(String v)         { this.nombreProducto = v; }

    public int    getCantidad()       { return cantidad; }
    public void   setCantidad(int v)                  { this.cantidad = v; }

    public int    getStockMinimo()    { return stockMinimo; }
    public void   setStockMinimo(int v)               { this.stockMinimo = v; }

    public String getUltimaActualizacion()            { return ultimaActualizacion; }
    public void   setUltimaActualizacion(String v)    { this.ultimaActualizacion = v; }

    /** Indica si el stock esta por debajo del minimo */
    public boolean esBajoStock() {
        return cantidad <= stockMinimo;
    }
}

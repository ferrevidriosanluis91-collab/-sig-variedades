package com.sigvariedades.dao;

import com.sigvariedades.conexion.ConexionDB;
import com.sigvariedades.modelo.Inventario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase InventarioDAO
 * Provee operaciones sobre la tabla 'inventario' usando JDBC.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class InventarioDAO {

    private final Connection conexion;

    public InventarioDAO() {
        this.conexion = ConexionDB.obtenerInstancia().obtenerConexion();
    }

    /** Consulta todo el inventario con nombre de producto */
    public List<Inventario> consultarInventarioCompleto() {
        List<Inventario> lista = new ArrayList<>();
        String sql = "SELECT i.*, p.nombre AS nombre_producto " +
                     "FROM inventario i JOIN productos p ON i.id_producto = p.id_producto " +
                     "ORDER BY p.nombre";
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Inventario inv = new Inventario();
                inv.setIdInventario(rs.getInt("id_inventario"));
                inv.setIdProducto(rs.getInt("id_producto"));
                inv.setNombreProducto(rs.getString("nombre_producto"));
                inv.setCantidad(rs.getInt("cantidad"));
                inv.setStockMinimo(rs.getInt("stock_minimo"));
                inv.setUltimaActualizacion(rs.getString("ultima_actualizacion"));
                lista.add(inv);
            }
        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error al consultar inventario: " + e.getMessage());
        }
        return lista;
    }

    /** Actualiza la cantidad en stock de un producto */
    public boolean actualizarCantidad(int idProducto, int nuevaCantidad) {
        String sql = "UPDATE inventario SET cantidad = ? WHERE id_producto = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, nuevaCantidad);
            ps.setInt(2, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error al actualizar cantidad: " + e.getMessage());
            return false;
        }
    }

    /** Actualiza el stock minimo de un producto */
    public boolean actualizarStockMinimo(int idProducto, int stockMinimo) {
        String sql = "UPDATE inventario SET stock_minimo = ? WHERE id_producto = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, stockMinimo);
            ps.setInt(2, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error al actualizar stock minimo: " + e.getMessage());
            return false;
        }
    }

    /** Disminuye el stock al realizar una venta */
    public boolean reducirStock(int idProducto, int cantidadVendida) {
        String sql = "UPDATE inventario SET cantidad = cantidad - ? WHERE id_producto = ? AND cantidad >= ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, cantidadVendida);
            ps.setInt(2, idProducto);
            ps.setInt(3, cantidadVendida);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error al reducir stock: " + e.getMessage());
            return false;
        }
    }

    /** Consulta productos con bajo stock */
    public List<Inventario> consultarBajoStock() {
        List<Inventario> lista = new ArrayList<>();
        String sql = "SELECT i.*, p.nombre AS nombre_producto " +
                     "FROM inventario i JOIN productos p ON i.id_producto = p.id_producto " +
                     "WHERE i.cantidad <= i.stock_minimo ORDER BY i.cantidad";
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Inventario inv = new Inventario();
                inv.setIdInventario(rs.getInt("id_inventario"));
                inv.setIdProducto(rs.getInt("id_producto"));
                inv.setNombreProducto(rs.getString("nombre_producto"));
                inv.setCantidad(rs.getInt("cantidad"));
                inv.setStockMinimo(rs.getInt("stock_minimo"));
                lista.add(inv);
            }
        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error al consultar bajo stock: " + e.getMessage());
        }
        return lista;
    }
}

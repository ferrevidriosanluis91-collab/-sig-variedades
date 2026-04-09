package com.sigvariedades.dao;

import com.sigvariedades.conexion.ConexionDB;
import com.sigvariedades.modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase ProductoDAO
 * Provee operaciones CRUD sobre la tabla 'productos' usando JDBC.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class ProductoDAO {

    private final Connection conexion;

    public ProductoDAO() {
        this.conexion = ConexionDB.obtenerInstancia().obtenerConexion();
    }

    // ----------------------------------------------------------------
    // INSERTAR
    // ----------------------------------------------------------------
    public boolean insertarProducto(Producto producto) {
        String sql = "INSERT INTO productos (nombre, descripcion, precio_compra, precio_venta, id_proveedor) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecioCompra());
            ps.setDouble(4, producto.getPrecioVenta());
            ps.setInt(5, producto.getIdProveedor());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                // Crear registro de inventario con stock 0
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int idNuevo = rs.getInt(1);
                    crearRegistroInventario(idNuevo);
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] Error al insertar producto: " + e.getMessage());
        }
        return false;
    }

    private void crearRegistroInventario(int idProducto) {
        String sql = "INSERT INTO inventario (id_producto, cantidad, stock_minimo) VALUES (?, 0, 5)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] Error creando inventario: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // CONSULTAR TODOS
    // ----------------------------------------------------------------
    public List<Producto> consultarTodosLosProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, pv.nombre AS nombre_proveedor " +
                     "FROM productos p LEFT JOIN proveedores pv ON p.id_proveedor = pv.id_proveedor " +
                     "ORDER BY p.nombre";
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Producto p = mapearProducto(rs);
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] Error al consultar productos: " + e.getMessage());
        }
        return lista;
    }

    // ----------------------------------------------------------------
    // CONSULTAR POR ID
    // ----------------------------------------------------------------
    public Producto consultarProductoPorId(int idProducto) {
        String sql = "SELECT p.*, pv.nombre AS nombre_proveedor " +
                     "FROM productos p LEFT JOIN proveedores pv ON p.id_proveedor = pv.id_proveedor " +
                     "WHERE p.id_producto = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearProducto(rs);
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] Error al buscar producto: " + e.getMessage());
        }
        return null;
    }

    // ----------------------------------------------------------------
    // ACTUALIZAR
    // ----------------------------------------------------------------
    public boolean actualizarProducto(Producto producto) {
        String sql = "UPDATE productos SET nombre=?, descripcion=?, precio_compra=?, precio_venta=?, id_proveedor=? WHERE id_producto=?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecioCompra());
            ps.setDouble(4, producto.getPrecioVenta());
            ps.setInt(5, producto.getIdProveedor());
            ps.setInt(6, producto.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------------
    // ELIMINAR
    // ----------------------------------------------------------------
    public boolean eliminarProducto(int idProducto) {
        String sql = "DELETE FROM productos WHERE id_producto = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------------
    // MAPEO AUXILIAR
    // ----------------------------------------------------------------
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecioCompra(rs.getDouble("precio_compra"));
        p.setPrecioVenta(rs.getDouble("precio_venta"));
        p.setIdProveedor(rs.getInt("id_proveedor"));
        p.setNombreProveedor(rs.getString("nombre_proveedor"));
        return p;
    }
}

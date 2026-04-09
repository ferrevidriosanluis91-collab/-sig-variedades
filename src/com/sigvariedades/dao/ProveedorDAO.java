package com.sigvariedades.dao;

import com.sigvariedades.conexion.ConexionDB;
import com.sigvariedades.modelo.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase ProveedorDAO
 * Provee operaciones CRUD sobre la tabla 'proveedores' usando JDBC.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class ProveedorDAO {

    private final Connection conexion;

    public ProveedorDAO() {
        this.conexion = ConexionDB.obtenerInstancia().obtenerConexion();
    }

    public boolean insertarProveedor(Proveedor proveedor) {
        String sql = "INSERT INTO proveedores (nombre, contacto, telefono, correo, direccion) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getContacto());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getCorreo());
            ps.setString(5, proveedor.getDireccion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProveedorDAO] Error al insertar: " + e.getMessage());
            return false;
        }
    }

    public List<Proveedor> consultarTodosLosProveedores() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedores ORDER BY nombre";
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setIdProveedor(rs.getInt("id_proveedor"));
                p.setNombre(rs.getString("nombre"));
                p.setContacto(rs.getString("contacto"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreo(rs.getString("correo"));
                p.setDireccion(rs.getString("direccion"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("[ProveedorDAO] Error al consultar: " + e.getMessage());
        }
        return lista;
    }

    public Proveedor consultarProveedorPorId(int idProveedor) {
        String sql = "SELECT * FROM proveedores WHERE id_proveedor = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProveedor);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Proveedor p = new Proveedor();
                p.setIdProveedor(rs.getInt("id_proveedor"));
                p.setNombre(rs.getString("nombre"));
                p.setContacto(rs.getString("contacto"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreo(rs.getString("correo"));
                p.setDireccion(rs.getString("direccion"));
                return p;
            }
        } catch (SQLException e) {
            System.err.println("[ProveedorDAO] Error al buscar: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizarProveedor(Proveedor proveedor) {
        String sql = "UPDATE proveedores SET nombre=?, contacto=?, telefono=?, correo=?, direccion=? WHERE id_proveedor=?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getContacto());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getCorreo());
            ps.setString(5, proveedor.getDireccion());
            ps.setInt(6, proveedor.getIdProveedor());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProveedorDAO] Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarProveedor(int idProveedor) {
        String sql = "DELETE FROM proveedores WHERE id_proveedor = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idProveedor);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProveedorDAO] Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}

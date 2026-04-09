package com.sigvariedades.dao;

import com.sigvariedades.conexion.ConexionDB;
import com.sigvariedades.modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase ClienteDAO
 * Provee operaciones CRUD sobre la tabla 'clientes' usando JDBC.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class ClienteDAO {

    private final Connection conexion;

    public ClienteDAO() {
        this.conexion = ConexionDB.obtenerInstancia().obtenerConexion();
    }

    // ----------------------------------------------------------------
    // INSERTAR
    // ----------------------------------------------------------------
    /**
     * Inserta un nuevo cliente en la base de datos.
     *
     * @param cliente objeto Cliente a insertar
     * @return true si la insercion fue exitosa
     */
    public boolean insertarCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes (nombre, apellido, telefono, correo, direccion) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getDireccion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error al insertar cliente: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------------
    // CONSULTAR TODOS
    // ----------------------------------------------------------------
    /**
     * Retorna la lista de todos los clientes registrados.
     *
     * @return lista de objetos Cliente
     */
    public List<Cliente> consultarTodosLosClientes() {
        List<Cliente> listaClientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY apellido, nombre";
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo"));
                c.setDireccion(rs.getString("direccion"));
                c.setFechaRegistro(rs.getString("fecha_registro"));
                listaClientes.add(c);
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error al consultar clientes: " + e.getMessage());
        }
        return listaClientes;
    }

    // ----------------------------------------------------------------
    // CONSULTAR POR ID
    // ----------------------------------------------------------------
    /**
     * Busca un cliente por su ID.
     *
     * @param idCliente identificador del cliente
     * @return objeto Cliente o null si no existe
     */
    public Cliente consultarClientePorId(int idCliente) {
        String sql = "SELECT * FROM clientes WHERE id_cliente = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente c = new Cliente();
                    c.setIdCliente(rs.getInt("id_cliente"));
                    c.setNombre(rs.getString("nombre"));
                    c.setApellido(rs.getString("apellido"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setCorreo(rs.getString("correo"));
                    c.setDireccion(rs.getString("direccion"));
                    c.setFechaRegistro(rs.getString("fecha_registro"));
                    return c;
                }
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error al buscar cliente: " + e.getMessage());
        }
        return null;
    }

    // ----------------------------------------------------------------
    // ACTUALIZAR
    // ----------------------------------------------------------------
    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param cliente objeto Cliente con datos actualizados
     * @return true si la actualizacion fue exitosa
     */
    public boolean actualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre=?, apellido=?, telefono=?, correo=?, direccion=? WHERE id_cliente=?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getDireccion());
            ps.setInt(6, cliente.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------------
    // ELIMINAR
    // ----------------------------------------------------------------
    /**
     * Elimina un cliente por su ID.
     *
     * @param idCliente identificador del cliente a eliminar
     * @return true si la eliminacion fue exitosa
     */
    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }
}

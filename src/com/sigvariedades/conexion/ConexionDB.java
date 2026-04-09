package com.sigvariedades.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase ConexionDB
 * Gestiona la conexion a la base de datos MySQL mediante JDBC.
 * Implementa el patron Singleton para mantener una unica instancia.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class ConexionDB {

    // Parametros de conexion
    private static final String URL      = "jdbc:mysql://localhost:3306/sig_variedades?useSSL=false&serverTimezone=America/Bogota";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = ""; // Cambiar segun configuracion local

    private static ConexionDB instancia;
    private Connection conexion;

    /**
     * Constructor privado: carga el driver y establece la conexion.
     */
    private ConexionDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("[ConexionDB] Conexion establecida correctamente.");
        } catch (ClassNotFoundException e) {
            System.err.println("[ConexionDB] Driver MySQL no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("[ConexionDB] Error al conectar con la base de datos: " + e.getMessage());
        }
    }

    /**
     * Retorna la unica instancia de ConexionDB (Singleton).
     *
     * @return instancia de ConexionDB
     */
    public static ConexionDB obtenerInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    /**
     * Retorna el objeto Connection activo.
     *
     * @return conexion JDBC
     */
    public Connection obtenerConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                instancia = new ConexionDB();
            }
        } catch (SQLException e) {
            System.err.println("[ConexionDB] Error verificando conexion: " + e.getMessage());
        }
        return conexion;
    }

    /**
     * Cierra la conexion activa con la base de datos.
     */
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("[ConexionDB] Conexion cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("[ConexionDB] Error al cerrar conexion: " + e.getMessage());
        }
    }
}

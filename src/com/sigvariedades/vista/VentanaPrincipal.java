package com.sigvariedades.vista;

import com.sigvariedades.dao.*;
import com.sigvariedades.modelo.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Clase VentanaPrincipal
 * Interfaz grafica principal del Sistema Integral de Gestion (SIG) Variedades.
 * Implementa pestanas para cada modulo: Clientes, Proveedores, Productos, Inventario.
 *
 * @author SIG Variedades
 * @version 1.0
 */
public class VentanaPrincipal extends JFrame {

    // DAOs
    private final ClienteDAO    clienteDAO    = new ClienteDAO();
    private final ProveedorDAO  proveedorDAO  = new ProveedorDAO();
    private final ProductoDAO   productoDAO   = new ProductoDAO();
    private final InventarioDAO inventarioDAO = new InventarioDAO();

    // Colores del tema
    private static final Color COLOR_PRIMARIO  = new Color(25, 65, 120);
    private static final Color COLOR_ACENTO    = new Color(255, 140, 0);
    private static final Color COLOR_FONDO     = new Color(245, 247, 250);
    private static final Color COLOR_BLANCO    = Color.WHITE;

    // --- Componentes Clientes ---
    private JTextField txtNombreCliente, txtApellidoCliente, txtTelefonoCliente,
                       txtCorreoCliente, txtDireccionCliente;
    private JTable     tablaClientes;
    private DefaultTableModel modeloTablaClientes;

    // --- Componentes Proveedores ---
    private JTextField txtNombreProveedor, txtContactoProveedor, txtTelefonoProveedor,
                       txtCorreoProveedor, txtDireccionProveedor;
    private JTable     tablaProveedores;
    private DefaultTableModel modeloTablaProveedores;

    // --- Componentes Productos ---
    private JTextField  txtNombreProducto, txtDescripcionProducto,
                        txtPrecioCompra, txtPrecioVenta;
    private JComboBox<Proveedor> cmbProveedorProducto;
    private JTable      tablaProductos;
    private DefaultTableModel modeloTablaProductos;

    // --- Componentes Inventario ---
    private JTable tablaInventario;
    private DefaultTableModel modeloTablaInventario;
    private JTextField txtCantidadInventario, txtStockMinimoInventario;

    public VentanaPrincipal() {
        configurarVentana();
        JTabbedPane pestanas = crearPestanas();
        add(pestanas);
        setVisible(true);
    }

    // ----------------------------------------------------------------
    // CONFIGURACION GENERAL
    // ----------------------------------------------------------------
    private void configurarVentana() {
        setTitle("SIG Variedades — Sistema Integral de Gestión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONDO);
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
    }

    private JTabbedPane crearPestanas() {
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setFont(new Font("Segoe UI", Font.BOLD, 13));
        pestanas.setBackground(COLOR_PRIMARIO);
        pestanas.addTab("👥 Clientes",     crearPanelClientes());
        pestanas.addTab("🏭 Proveedores",  crearPanelProveedores());
        pestanas.addTab("📦 Productos",    crearPanelProductos());
        pestanas.addTab("📊 Inventario",   crearPanelInventario());
        return pestanas;
    }

    // ----------------------------------------------------------------
    // PANEL CLIENTES
    // ----------------------------------------------------------------
    private JPanel crearPanelClientes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Formulario
        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));
        formulario.setBackground(COLOR_FONDO);
        txtNombreCliente    = nuevoCampo();
        txtApellidoCliente  = nuevoCampo();
        txtTelefonoCliente  = nuevoCampo();
        txtCorreoCliente    = nuevoCampo();
        txtDireccionCliente = nuevoCampo();
        formulario.add(etiqueta("Nombre:"));      formulario.add(txtNombreCliente);
        formulario.add(etiqueta("Apellido:"));    formulario.add(txtApellidoCliente);
        formulario.add(etiqueta("Teléfono:"));    formulario.add(txtTelefonoCliente);
        formulario.add(etiqueta("Correo:"));      formulario.add(txtCorreoCliente);
        formulario.add(etiqueta("Dirección:"));   formulario.add(txtDireccionCliente);

        // Botones CRUD
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botones.setBackground(COLOR_FONDO);
        JButton btnInsertar   = crearBoton("➕ Insertar",   COLOR_PRIMARIO);
        JButton btnActualizar = crearBoton("✏️ Actualizar", new Color(34, 139, 34));
        JButton btnEliminar   = crearBoton("🗑️ Eliminar",   new Color(180, 30, 30));
        JButton btnLimpiar    = crearBoton("🔄 Limpiar",    Color.GRAY);
        botones.add(btnInsertar); botones.add(btnActualizar);
        botones.add(btnEliminar); botones.add(btnLimpiar);

        // Tabla
        modeloTablaClientes = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Apellido", "Teléfono", "Correo", "Dirección", "Registro"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaClientes = new JTable(modeloTablaClientes);
        estilizarTabla(tablaClientes);
        JScrollPane scroll = new JScrollPane(tablaClientes);

        // Eventos
        btnInsertar.addActionListener(e -> insertarCliente());
        btnActualizar.addActionListener(e -> actualizarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnLimpiar.addActionListener(e -> limpiarCamposCliente());
        tablaClientes.getSelectionModel().addListSelectionListener(e -> cargarClienteEnFormulario());

        JPanel norte = new JPanel(new BorderLayout());
        norte.setBackground(COLOR_FONDO);
        norte.add(formulario, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        cargarTablaClientes();
        return panel;
    }

    private void insertarCliente() {
        if (txtNombreCliente.getText().trim().isEmpty()) {
            mostrarError("El nombre es obligatorio.");
            return;
        }
        Cliente c = new Cliente();
        c.setNombre(txtNombreCliente.getText().trim());
        c.setApellido(txtApellidoCliente.getText().trim());
        c.setTelefono(txtTelefonoCliente.getText().trim());
        c.setCorreo(txtCorreoCliente.getText().trim());
        c.setDireccion(txtDireccionCliente.getText().trim());
        if (clienteDAO.insertarCliente(c)) {
            mostrarExito("Cliente registrado correctamente.");
            limpiarCamposCliente();
            cargarTablaClientes();
        } else {
            mostrarError("No se pudo registrar el cliente.");
        }
    }

    private void actualizarCliente() {
        int fila = tablaClientes.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un cliente de la tabla."); return; }
        int idCliente = (int) modeloTablaClientes.getValueAt(fila, 0);
        Cliente c = new Cliente();
        c.setIdCliente(idCliente);
        c.setNombre(txtNombreCliente.getText().trim());
        c.setApellido(txtApellidoCliente.getText().trim());
        c.setTelefono(txtTelefonoCliente.getText().trim());
        c.setCorreo(txtCorreoCliente.getText().trim());
        c.setDireccion(txtDireccionCliente.getText().trim());
        if (clienteDAO.actualizarCliente(c)) {
            mostrarExito("Cliente actualizado correctamente.");
            limpiarCamposCliente();
            cargarTablaClientes();
        } else {
            mostrarError("No se pudo actualizar el cliente.");
        }
    }

    private void eliminarCliente() {
        int fila = tablaClientes.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un cliente de la tabla."); return; }
        int idCliente = (int) modeloTablaClientes.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Seguro que deseas eliminar este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            if (clienteDAO.eliminarCliente(idCliente)) {
                mostrarExito("Cliente eliminado.");
                cargarTablaClientes();
                limpiarCamposCliente();
            } else {
                mostrarError("No se pudo eliminar el cliente.");
            }
        }
    }

    private void cargarTablaClientes() {
        modeloTablaClientes.setRowCount(0);
        List<Cliente> lista = clienteDAO.consultarTodosLosClientes();
        for (Cliente c : lista) {
            modeloTablaClientes.addRow(new Object[]{
                c.getIdCliente(), c.getNombre(), c.getApellido(),
                c.getTelefono(), c.getCorreo(), c.getDireccion(), c.getFechaRegistro()
            });
        }
    }

    private void cargarClienteEnFormulario() {
        int fila = tablaClientes.getSelectedRow();
        if (fila < 0) return;
        txtNombreCliente.setText((String) modeloTablaClientes.getValueAt(fila, 1));
        txtApellidoCliente.setText((String) modeloTablaClientes.getValueAt(fila, 2));
        txtTelefonoCliente.setText((String) modeloTablaClientes.getValueAt(fila, 3));
        txtCorreoCliente.setText((String) modeloTablaClientes.getValueAt(fila, 4));
        txtDireccionCliente.setText((String) modeloTablaClientes.getValueAt(fila, 5));
    }

    private void limpiarCamposCliente() {
        txtNombreCliente.setText(""); txtApellidoCliente.setText("");
        txtTelefonoCliente.setText(""); txtCorreoCliente.setText("");
        txtDireccionCliente.setText(""); tablaClientes.clearSelection();
    }

    // ----------------------------------------------------------------
    // PANEL PROVEEDORES
    // ----------------------------------------------------------------
    private JPanel crearPanelProveedores() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));
        formulario.setBackground(COLOR_FONDO);
        txtNombreProveedor   = nuevoCampo();
        txtContactoProveedor = nuevoCampo();
        txtTelefonoProveedor = nuevoCampo();
        txtCorreoProveedor   = nuevoCampo();
        txtDireccionProveedor = nuevoCampo();
        formulario.add(etiqueta("Nombre empresa:")); formulario.add(txtNombreProveedor);
        formulario.add(etiqueta("Contacto:"));       formulario.add(txtContactoProveedor);
        formulario.add(etiqueta("Teléfono:"));       formulario.add(txtTelefonoProveedor);
        formulario.add(etiqueta("Correo:"));         formulario.add(txtCorreoProveedor);
        formulario.add(etiqueta("Dirección:"));      formulario.add(txtDireccionProveedor);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botones.setBackground(COLOR_FONDO);
        JButton btnInsertar   = crearBoton("➕ Insertar",   COLOR_PRIMARIO);
        JButton btnActualizar = crearBoton("✏️ Actualizar", new Color(34, 139, 34));
        JButton btnEliminar   = crearBoton("🗑️ Eliminar",   new Color(180, 30, 30));
        JButton btnLimpiar    = crearBoton("🔄 Limpiar",    Color.GRAY);
        botones.add(btnInsertar); botones.add(btnActualizar);
        botones.add(btnEliminar); botones.add(btnLimpiar);

        modeloTablaProveedores = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Contacto", "Teléfono", "Correo", "Dirección"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaProveedores = new JTable(modeloTablaProveedores);
        estilizarTabla(tablaProveedores);

        btnInsertar.addActionListener(e -> insertarProveedor());
        btnActualizar.addActionListener(e -> actualizarProveedor());
        btnEliminar.addActionListener(e -> eliminarProveedor());
        btnLimpiar.addActionListener(e -> limpiarCamposProveedor());
        tablaProveedores.getSelectionModel().addListSelectionListener(e -> cargarProveedorEnFormulario());

        JPanel norte = new JPanel(new BorderLayout());
        norte.setBackground(COLOR_FONDO);
        norte.add(formulario, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaProveedores), BorderLayout.CENTER);
        cargarTablaProveedores();
        return panel;
    }

    private void insertarProveedor() {
        if (txtNombreProveedor.getText().trim().isEmpty()) { mostrarError("El nombre es obligatorio."); return; }
        Proveedor p = new Proveedor(0, txtNombreProveedor.getText().trim(),
            txtContactoProveedor.getText().trim(), txtTelefonoProveedor.getText().trim(),
            txtCorreoProveedor.getText().trim(), txtDireccionProveedor.getText().trim());
        if (proveedorDAO.insertarProveedor(p)) { mostrarExito("Proveedor registrado."); limpiarCamposProveedor(); cargarTablaProveedores(); }
        else mostrarError("No se pudo registrar el proveedor.");
    }

    private void actualizarProveedor() {
        int fila = tablaProveedores.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un proveedor."); return; }
        Proveedor p = new Proveedor((int) modeloTablaProveedores.getValueAt(fila, 0),
            txtNombreProveedor.getText().trim(), txtContactoProveedor.getText().trim(),
            txtTelefonoProveedor.getText().trim(), txtCorreoProveedor.getText().trim(),
            txtDireccionProveedor.getText().trim());
        if (proveedorDAO.actualizarProveedor(p)) { mostrarExito("Proveedor actualizado."); limpiarCamposProveedor(); cargarTablaProveedores(); }
        else mostrarError("No se pudo actualizar.");
    }

    private void eliminarProveedor() {
        int fila = tablaProveedores.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un proveedor."); return; }
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar proveedor?", "Confirmar",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (proveedorDAO.eliminarProveedor((int) modeloTablaProveedores.getValueAt(fila, 0)))
                { mostrarExito("Proveedor eliminado."); cargarTablaProveedores(); limpiarCamposProveedor(); }
            else mostrarError("No se pudo eliminar.");
        }
    }

    private void cargarTablaProveedores() {
        modeloTablaProveedores.setRowCount(0);
        for (Proveedor p : proveedorDAO.consultarTodosLosProveedores())
            modeloTablaProveedores.addRow(new Object[]{p.getIdProveedor(), p.getNombre(),
                p.getContacto(), p.getTelefono(), p.getCorreo(), p.getDireccion()});
    }

    private void cargarProveedorEnFormulario() {
        int fila = tablaProveedores.getSelectedRow(); if (fila < 0) return;
        txtNombreProveedor.setText((String) modeloTablaProveedores.getValueAt(fila, 1));
        txtContactoProveedor.setText((String) modeloTablaProveedores.getValueAt(fila, 2));
        txtTelefonoProveedor.setText((String) modeloTablaProveedores.getValueAt(fila, 3));
        txtCorreoProveedor.setText((String) modeloTablaProveedores.getValueAt(fila, 4));
        txtDireccionProveedor.setText((String) modeloTablaProveedores.getValueAt(fila, 5));
    }

    private void limpiarCamposProveedor() {
        txtNombreProveedor.setText(""); txtContactoProveedor.setText("");
        txtTelefonoProveedor.setText(""); txtCorreoProveedor.setText("");
        txtDireccionProveedor.setText(""); tablaProveedores.clearSelection();
    }

    // ----------------------------------------------------------------
    // PANEL PRODUCTOS
    // ----------------------------------------------------------------
    private JPanel crearPanelProductos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));
        formulario.setBackground(COLOR_FONDO);
        txtNombreProducto    = nuevoCampo();
        txtDescripcionProducto = nuevoCampo();
        txtPrecioCompra      = nuevoCampo();
        txtPrecioVenta       = nuevoCampo();
        cmbProveedorProducto = new JComboBox<>();
        cargarProveedoresEnCombo();

        formulario.add(etiqueta("Nombre:"));       formulario.add(txtNombreProducto);
        formulario.add(etiqueta("Descripción:"));  formulario.add(txtDescripcionProducto);
        formulario.add(etiqueta("Precio compra:")); formulario.add(txtPrecioCompra);
        formulario.add(etiqueta("Precio venta:")); formulario.add(txtPrecioVenta);
        formulario.add(etiqueta("Proveedor:"));    formulario.add(cmbProveedorProducto);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botones.setBackground(COLOR_FONDO);
        JButton btnInsertar   = crearBoton("➕ Insertar",   COLOR_PRIMARIO);
        JButton btnActualizar = crearBoton("✏️ Actualizar", new Color(34, 139, 34));
        JButton btnEliminar   = crearBoton("🗑️ Eliminar",   new Color(180, 30, 30));
        JButton btnLimpiar    = crearBoton("🔄 Limpiar",    Color.GRAY);
        botones.add(btnInsertar); botones.add(btnActualizar);
        botones.add(btnEliminar); botones.add(btnLimpiar);

        modeloTablaProductos = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Descripción", "Precio Compra", "Precio Venta", "Proveedor"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaProductos = new JTable(modeloTablaProductos);
        estilizarTabla(tablaProductos);

        btnInsertar.addActionListener(e -> insertarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnLimpiar.addActionListener(e -> limpiarCamposProducto());
        tablaProductos.getSelectionModel().addListSelectionListener(e -> cargarProductoEnFormulario());

        JPanel norte = new JPanel(new BorderLayout());
        norte.setBackground(COLOR_FONDO);
        norte.add(formulario, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);
        cargarTablaProductos();
        return panel;
    }

    private void cargarProveedoresEnCombo() {
        cmbProveedorProducto.removeAllItems();
        for (Proveedor p : proveedorDAO.consultarTodosLosProveedores())
            cmbProveedorProducto.addItem(p);
    }

    private void insertarProducto() {
        try {
            Producto p = new Producto(0, txtNombreProducto.getText().trim(),
                txtDescripcionProducto.getText().trim(),
                Double.parseDouble(txtPrecioCompra.getText().trim()),
                Double.parseDouble(txtPrecioVenta.getText().trim()),
                ((Proveedor) cmbProveedorProducto.getSelectedItem()).getIdProveedor());
            if (productoDAO.insertarProducto(p)) { mostrarExito("Producto registrado."); limpiarCamposProducto(); cargarTablaProductos(); }
            else mostrarError("No se pudo registrar el producto.");
        } catch (NumberFormatException e) { mostrarError("Los precios deben ser valores numéricos."); }
    }

    private void actualizarProducto() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un producto."); return; }
        try {
            Producto p = new Producto((int) modeloTablaProductos.getValueAt(fila, 0),
                txtNombreProducto.getText().trim(), txtDescripcionProducto.getText().trim(),
                Double.parseDouble(txtPrecioCompra.getText().trim()),
                Double.parseDouble(txtPrecioVenta.getText().trim()),
                ((Proveedor) cmbProveedorProducto.getSelectedItem()).getIdProveedor());
            if (productoDAO.actualizarProducto(p)) { mostrarExito("Producto actualizado."); limpiarCamposProducto(); cargarTablaProductos(); }
            else mostrarError("No se pudo actualizar.");
        } catch (NumberFormatException e) { mostrarError("Valores numéricos inválidos."); }
    }

    private void eliminarProducto() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un producto."); return; }
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar producto?", "Confirmar",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (productoDAO.eliminarProducto((int) modeloTablaProductos.getValueAt(fila, 0)))
                { mostrarExito("Producto eliminado."); cargarTablaProductos(); limpiarCamposProducto(); }
            else mostrarError("No se pudo eliminar. Puede tener ventas asociadas.");
        }
    }

    private void cargarTablaProductos() {
        modeloTablaProductos.setRowCount(0);
        for (Producto p : productoDAO.consultarTodosLosProductos())
            modeloTablaProductos.addRow(new Object[]{p.getIdProducto(), p.getNombre(),
                p.getDescripcion(), "$" + p.getPrecioCompra(), "$" + p.getPrecioVenta(), p.getNombreProveedor()});
    }

    private void cargarProductoEnFormulario() {
        int fila = tablaProductos.getSelectedRow(); if (fila < 0) return;
        txtNombreProducto.setText((String) modeloTablaProductos.getValueAt(fila, 1));
        txtDescripcionProducto.setText((String) modeloTablaProductos.getValueAt(fila, 2));
        txtPrecioCompra.setText(modeloTablaProductos.getValueAt(fila, 3).toString().replace("$", ""));
        txtPrecioVenta.setText(modeloTablaProductos.getValueAt(fila, 4).toString().replace("$", ""));
    }

    private void limpiarCamposProducto() {
        txtNombreProducto.setText(""); txtDescripcionProducto.setText("");
        txtPrecioCompra.setText(""); txtPrecioVenta.setText("");
        tablaProductos.clearSelection();
    }

    // ----------------------------------------------------------------
    // PANEL INVENTARIO
    // ----------------------------------------------------------------
    private JPanel crearPanelInventario() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        controles.setBackground(COLOR_FONDO);
        txtCantidadInventario    = nuevoCampo(); txtCantidadInventario.setPreferredSize(new Dimension(80, 30));
        txtStockMinimoInventario = nuevoCampo(); txtStockMinimoInventario.setPreferredSize(new Dimension(80, 30));
        JButton btnActualizar = crearBoton("✏️ Actualizar Stock",  new Color(34, 139, 34));
        JButton btnBajoStock  = crearBoton("⚠️ Ver Bajo Stock",    new Color(180, 30, 30));
        JButton btnRefrescar  = crearBoton("🔄 Refrescar",         COLOR_PRIMARIO);
        controles.add(etiqueta("Cantidad:")); controles.add(txtCantidadInventario);
        controles.add(etiqueta("Stock mínimo:")); controles.add(txtStockMinimoInventario);
        controles.add(btnActualizar); controles.add(btnBajoStock); controles.add(btnRefrescar);

        modeloTablaInventario = new DefaultTableModel(
            new String[]{"ID Inventario", "Producto", "Cantidad", "Stock Mínimo", "Estado", "Última Actualización"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaInventario = new JTable(modeloTablaInventario);
        estilizarTabla(tablaInventario);

        btnActualizar.addActionListener(e -> actualizarInventario());
        btnBajoStock.addActionListener(e -> mostrarBajoStock());
        btnRefrescar.addActionListener(e -> cargarTablaInventario());

        panel.add(controles, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaInventario), BorderLayout.CENTER);
        cargarTablaInventario();
        return panel;
    }

    private void actualizarInventario() {
        int fila = tablaInventario.getSelectedRow();
        if (fila < 0) { mostrarError("Selecciona un producto del inventario."); return; }
        try {
            int idProducto  = (int) modeloTablaInventario.getValueAt(fila, 0);
            // Usamos id_inventario como id_producto aqui (ver DAO)
            int cantidad    = Integer.parseInt(txtCantidadInventario.getText().trim());
            int stockMinimo = Integer.parseInt(txtStockMinimoInventario.getText().trim());
            boolean ok1 = inventarioDAO.actualizarCantidad(idProducto, cantidad);
            boolean ok2 = inventarioDAO.actualizarStockMinimo(idProducto, stockMinimo);
            if (ok1 && ok2) { mostrarExito("Inventario actualizado."); cargarTablaInventario(); }
            else mostrarError("No se pudo actualizar el inventario.");
        } catch (NumberFormatException e) { mostrarError("Ingresa valores numéricos enteros."); }
    }

    private void mostrarBajoStock() {
        modeloTablaInventario.setRowCount(0);
        for (Inventario inv : inventarioDAO.consultarBajoStock())
            modeloTablaInventario.addRow(new Object[]{
                inv.getIdProducto(), inv.getNombreProducto(), inv.getCantidad(),
                inv.getStockMinimo(), "⚠️ BAJO STOCK", inv.getUltimaActualizacion()});
    }

    private void cargarTablaInventario() {
        modeloTablaInventario.setRowCount(0);
        for (Inventario inv : inventarioDAO.consultarInventarioCompleto())
            modeloTablaInventario.addRow(new Object[]{
                inv.getIdProducto(), inv.getNombreProducto(), inv.getCantidad(),
                inv.getStockMinimo(), inv.esBajoStock() ? "⚠️ Bajo" : "✅ OK",
                inv.getUltimaActualizacion()});
    }

    // ----------------------------------------------------------------
    // UTILIDADES DE UI
    // ----------------------------------------------------------------
    private JTextField nuevoCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 190, 210)),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return campo;
    }

    private JLabel etiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(COLOR_PRIMARIO);
        return lbl;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(color);
        btn.setForeground(COLOR_BLANCO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 35));
        return btn;
    }

    private void estilizarTabla(JTable tabla) {
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabla.getTableHeader().setBackground(COLOR_PRIMARIO);
        tabla.getTableHeader().setForeground(COLOR_BLANCO);
        tabla.setSelectionBackground(new Color(200, 220, 255));
        tabla.setGridColor(new Color(220, 225, 235));
    }

    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ----------------------------------------------------------------
    // MAIN
    // ----------------------------------------------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(VentanaPrincipal::new);
    }
}

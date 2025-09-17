import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;

class Cliente {
    private final String nombre;
    private final String telefono;

    public Cliente(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }

    @Override
    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}

class Producto {
    private final String nombre;
    private final double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return nombre + " - $" + String.format("%.2f", precio);
    }
}

class ItemPedido {
    private final Producto producto;
    private final int cantidad;

    public ItemPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return producto.getNombre() + " x" + cantidad + " = $" + String.format("%.2f", getSubtotal());
    }
}

enum EstadoPedido {
    PENDIENTE("Pendiente"),
    EN_PREPARACION("En preparación"),
    ENTREGADO("Entregado");

    private final String display;

    EstadoPedido(String display) {
        this.display = display;
    }

    @Override
    public String toString() {
        return display;
    }
}

class Pedido {
    private final Cliente cliente;
    private final String empleado;
    private EstadoPedido estado;
    private final java.util.List<ItemPedido> items;
    private static int contadorPedidos = 1;
    private final int numeroPedido;

    public Pedido(Cliente cliente, String empleado) {
        this.cliente = cliente;
        this.empleado = empleado;
        this.estado = EstadoPedido.PENDIENTE;
        this.items = new ArrayList<>();
        this.numeroPedido = contadorPedidos++;
    }

    public Cliente getCliente() { return cliente; }
    public String getEmpleado() { return empleado; }
    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }
    public java.util.List<ItemPedido> getItems() { return Collections.unmodifiableList(items); }
    public int getNumeroPedido() { return numeroPedido; }

    public void agregarItem(Producto producto, int cantidad) {
        for (int i = 0; i < items.size(); i++) {
            ItemPedido item = items.get(i);
            if (item.getProducto().getNombre().equals(producto.getNombre())) {
                items.set(i, new ItemPedido(producto, item.getCantidad() + cantidad));
                return;
            }
        }
        items.add(new ItemPedido(producto, cantidad));
    }

    public double calcularTotal() {
        return items.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    @Override
    public String toString() {
        return "Pedido #" + numeroPedido + " - " + cliente.getNombre() + " (" + estado + ") - $" + String.format("%.2f", calcularTotal());
    }
}

public class CafeteriaApp extends JFrame {
    private DefaultListModel<Cliente> clientesModel = new DefaultListModel<>();
    private DefaultListModel<Producto> productosModel = new DefaultListModel<>();
    private DefaultListModel<Pedido> pedidosModel = new DefaultListModel<>();
    private DefaultListModel<ItemPedido> pedidoItemsModel = new DefaultListModel<>();

    private JList<Cliente> listaClientes = new JList<>(clientesModel);
    private JList<Producto> listaProductos = new JList<>(productosModel);
    private JList<Pedido> listaPedidos = new JList<>(pedidosModel);
    private JList<ItemPedido> listaItemsPedido = new JList<>(pedidoItemsModel);

    private JTextField txtNombreCliente = new JTextField(10);
    private JTextField txtTelefonoCliente = new JTextField(10);
    private JTextField txtEmpleado = new JTextField(10);

    private JComboBox<EstadoPedido> comboEstado = new JComboBox<>(EstadoPedido.values());

    private JList<Cliente> listaClientesPedidos;
    private JList<Producto> listaProductosPedidos;

    private JLabel lblTotal = new JLabel("TOTAL: $0.00");

    private Action accionNuevoPedido;
    private Action accionAgregarProducto;
    private Action accionActualizarEstado;
    private Action accionVerTicket;
    private Action accionEliminarPedido;
    private Action accionIrClientes;
    private Action accionIrProductos;
    private Action accionIrPedidos;
    private Action accionSalir;

    private JTabbedPane tabs;

    public CafeteriaApp() {
        setTitle("Sistema de Pedidos - Cafetería");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 600);

        inicializarDatosEjemplo();
        crearAcciones();
        setJMenuBar(crearMenu());

        tabs = new JTabbedPane();
        tabs.addTab("Clientes", crearPanelClientes());
        tabs.addTab("Productos", crearPanelProductos());
        tabs.addTab("Pedidos", crearPanelPedidos());

        add(tabs);
        setLocationRelativeTo(null);
        setVisible(true);
        actualizarHabilitacionAcciones();
    }

    private void inicializarDatosEjemplo() {
        clientesModel.addElement(new Cliente("Juan Pérez", "123-456-7890"));
        clientesModel.addElement(new Cliente("María García", "987-654-3210"));
        productosModel.addElement(new Producto("Café Americano", 3.50));
        productosModel.addElement(new Producto("Cappuccino", 4.00));
        productosModel.addElement(new Producto("Latte", 4.50));
        productosModel.addElement(new Producto("Croissant", 2.50));
        productosModel.addElement(new Producto("Sandwich", 6.00));
    }

    private void crearAcciones() {
        accionIrClientes = new AbstractAction("Ir a Clientes") {
            public void actionPerformed(ActionEvent e) { tabs.setSelectedIndex(0); }
        };
        accionIrClientes.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_1, InputEvent.CTRL_DOWN_MASK));
        accionIrClientes.putValue(Action.MNEMONIC_KEY, KeyEvent.VK_C);

        accionIrProductos = new AbstractAction("Ir a Productos") {
            public void actionPerformed(ActionEvent e) { tabs.setSelectedIndex(1); }
        };
        accionIrProductos.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_2, InputEvent.CTRL_DOWN_MASK));
        accionIrProductos.putValue(Action.MNEMONIC_KEY, KeyEvent.VK_P);

        accionIrPedidos = new AbstractAction("Ir a Pedidos") {
            public void actionPerformed(ActionEvent e) { tabs.setSelectedIndex(2); }
        };
        accionIrPedidos.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_3, InputEvent.CTRL_DOWN_MASK));
        accionIrPedidos.putValue(Action.MNEMONIC_KEY, KeyEvent.VK_D);

        accionSalir = new AbstractAction("Salir") {
            public void actionPerformed(ActionEvent e) {
                int r = JOptionPane.showConfirmDialog(CafeteriaApp.this, "¿Desea salir?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION) dispose();
            }
        };
        accionSalir.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        accionSalir.putValue(Action.MNEMONIC_KEY, KeyEvent.VK_S);

        accionNuevoPedido = new AbstractAction("Nuevo Pedido") {
            public void actionPerformed(ActionEvent e) {
                tabs.setSelectedIndex(2);
                Cliente cliente = listaClientesPedidos.getSelectedValue();
                String empleado = txtEmpleado.getText().trim();
                if (cliente != null && !empleado.isEmpty()) {
                    Pedido pedido = new Pedido(cliente, empleado);
                    pedidosModel.addElement(pedido);
                    listaPedidos.setSelectedValue(pedido, true);
                    actualizarDetallePedido(pedido);
                    JOptionPane.showMessageDialog(CafeteriaApp.this, "Pedido creado exitosamente");
                } else {
                    JOptionPane.showMessageDialog(CafeteriaApp.this, "Seleccione un cliente y escriba el nombre del empleado");
                }
            }
        };
        accionNuevoPedido.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        accionNuevoPedido.putValue(Action.SHORT_DESCRIPTION, "Crear un nuevo pedido (Ctrl+N)");

        accionAgregarProducto = new AbstractAction("Agregar Producto") {
            public void actionPerformed(ActionEvent e) {
                Pedido pedido = listaPedidos.getSelectedValue();
                Producto producto = listaProductosPedidos.getSelectedValue();
                if (pedido != null && producto != null) {
                    if (pedido.getEstado() == EstadoPedido.ENTREGADO) {
                        JOptionPane.showMessageDialog(CafeteriaApp.this, "No se pueden modificar pedidos entregados");
                        return;
                    }
                    Integer cantidad = solicitarCantidad();
                    if (cantidad != null && cantidad > 0) {
                        pedido.agregarItem(producto, cantidad);
                        refrescarPedidoEnLista(pedido);
                        actualizarDetallePedido(pedido);
                        JOptionPane.showMessageDialog(CafeteriaApp.this, "Producto agregado al pedido");
                    }
                } else {
                    JOptionPane.showMessageDialog(CafeteriaApp.this, "Seleccione un pedido y un producto");
                }
            }
        };
        accionAgregarProducto.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));
        accionAgregarProducto.putValue(Action.SHORT_DESCRIPTION, "Agregar producto al pedido seleccionado (Ctrl+A)");

        accionActualizarEstado = new AbstractAction("Actualizar Estado") {
            public void actionPerformed(ActionEvent e) {
                Pedido pedido = listaPedidos.getSelectedValue();
                if (pedido != null) {
                    EstadoPedido nuevoEstado = (EstadoPedido) comboEstado.getSelectedItem();
                    pedido.setEstado(nuevoEstado);
                    refrescarPedidoEnLista(pedido);
                    actualizarDetallePedido(pedido);
                    JOptionPane.showMessageDialog(CafeteriaApp.this, "Estado actualizado a: " + nuevoEstado);
                } else {
                    JOptionPane.showMessageDialog(CafeteriaApp.this, "Seleccione un pedido");
                }
            }
        };
        accionActualizarEstado.putValue(Action.SHORT_DESCRIPTION, "Aplica el estado seleccionado al pedido actual");

        accionVerTicket = new AbstractAction("Ver Ticket") {
            public void actionPerformed(ActionEvent e) {
                Pedido pedido = listaPedidos.getSelectedValue();
                if (pedido != null) mostrarTicket(pedido);
                else JOptionPane.showMessageDialog(CafeteriaApp.this, "Seleccione un pedido");
            }
        };
        accionVerTicket.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK));
        accionVerTicket.putValue(Action.SHORT_DESCRIPTION, "Mostrar ticket del pedido (Ctrl+P)");

        accionEliminarPedido = new AbstractAction("Eliminar Pedido") {
            public void actionPerformed(ActionEvent e) {
                Pedido pedido = listaPedidos.getSelectedValue();
                if (pedido != null) {
                    int r = JOptionPane.showConfirmDialog(CafeteriaApp.this, "¿Está seguro de eliminar este pedido?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                    if (r == JOptionPane.YES_OPTION) {
                        pedidosModel.removeElement(pedido);
                        pedidoItemsModel.clear();
                        lblTotal.setText("TOTAL: $0.00");
                        actualizarHabilitacionAcciones();
                        JOptionPane.showMessageDialog(CafeteriaApp.this, "Pedido eliminado");
                    }
                } else {
                    JOptionPane.showMessageDialog(CafeteriaApp.this, "Seleccione un pedido para eliminar");
                }
            }
        };
        accionEliminarPedido.putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0));
        accionEliminarPedido.putValue(Action.SHORT_DESCRIPTION, "Eliminar el pedido seleccionado");
    }

    private JMenuBar crearMenu() {
        JMenuBar bar = new JMenuBar();

        JMenu archivo = new JMenu("Archivo");
        archivo.setMnemonic(KeyEvent.VK_A);
        archivo.add(new JMenuItem(accionNuevoPedido));
        archivo.add(new JMenuItem(accionVerTicket));
        archivo.addSeparator();
        archivo.add(new JMenuItem(accionSalir));

        JMenu editar = new JMenu("Editar");
        editar.setMnemonic(KeyEvent.VK_E);
        editar.add(new JMenuItem(accionEliminarPedido));

        JMenu ver = new JMenu("Ver");
        ver.setMnemonic(KeyEvent.VK_V);
        ver.add(new JMenuItem(accionIrClientes));
        ver.add(new JMenuItem(accionIrProductos));
        ver.add(new JMenuItem(accionIrPedidos));

        JMenu pedidos = new JMenu("Pedidos");
        pedidos.setMnemonic(KeyEvent.VK_P);
        pedidos.add(new JMenuItem(accionNuevoPedido));
        pedidos.add(new JMenuItem(accionAgregarProducto));
        pedidos.add(new JMenuItem(accionActualizarEstado));
        pedidos.add(new JMenuItem(accionVerTicket));
        pedidos.add(new JMenuItem(accionEliminarPedido));

        JMenu ayuda = new JMenu("Ayuda");
        ayuda.setMnemonic(KeyEvent.VK_Y);
        JMenuItem acerca = new JMenuItem("Acerca de…");
        acerca.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Sistema de Pedidos - Cafetería\nVersión 1.0", "Acerca de", JOptionPane.INFORMATION_MESSAGE));
        ayuda.add(acerca);

        bar.add(archivo);
        bar.add(editar);
        bar.add(ver);
        bar.add(pedidos);
        bar.add(ayuda);

        for (MenuElement m : bar.getSubElements()) {
            if (m instanceof JMenu) {
                for (MenuElement mi : ((JMenu) m).getSubElements()) {
                    if (mi instanceof JMenuItem) {
                        KeyStroke ks = ((JMenuItem) mi).getAccelerator();
                        if (ks != null) ((JMenuItem) mi).setAccelerator(ks);
                    }
                }
            }
        }
        return bar;
    }

    private JPanel crearPanelClientes() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel();
        form.add(new JLabel("Nombre:"));
        form.add(txtNombreCliente);
        form.add(new JLabel("Teléfono:"));
        form.add(txtTelefonoCliente);
        JButton btn = new JButton("Agregar Cliente");
        form.add(btn);
        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(listaClientes), BorderLayout.CENTER);

        btn.addActionListener(e -> {
            String nombre = txtNombreCliente.getText().trim();
            String telefono = txtTelefonoCliente.getText().trim();
            if (!nombre.isEmpty() && !telefono.isEmpty()) {
                clientesModel.addElement(new Cliente(nombre, telefono));
                txtNombreCliente.setText("");
                txtTelefonoCliente.setText("");
                JOptionPane.showMessageDialog(this, "Cliente agregado exitosamente");
            } else {
                JOptionPane.showMessageDialog(this, "Por favor complete todos los campos");
            }
        });
        return panel;
    }

    private JPanel crearPanelProductos() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel();
        JTextField txtNombreProducto = new JTextField(10);
        JTextField txtPrecioProducto = new JTextField(5);
        JButton btn = new JButton("Agregar Producto");
        form.add(new JLabel("Producto:"));
        form.add(txtNombreProducto);
        form.add(new JLabel("Precio:"));
        form.add(txtPrecioProducto);
        form.add(btn);
        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(listaProductos), BorderLayout.CENTER);

        btn.addActionListener(e -> {
            String nombre = txtNombreProducto.getText().trim();
            try {
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor ingrese el nombre del producto");
                    return;
                }
                double precio = Double.parseDouble(txtPrecioProducto.getText());
                if (precio <= 0) {
                    JOptionPane.showMessageDialog(this, "El precio debe ser mayor que 0");
                    return;
                }
                productosModel.addElement(new Producto(nombre, precio));
                txtNombreProducto.setText("");
                txtPrecioProducto.setText("");
                JOptionPane.showMessageDialog(this, "Producto agregado exitosamente");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingrese un precio válido");
            }
        });
        return panel;
    }

    private JPanel crearPanelPedidos() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fila1.add(new JLabel("Empleado:"));
        fila1.add(txtEmpleado);
        fila1.add(new JLabel("Estado:"));
        fila1.add(comboEstado);

        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fila2.add(new JButton(accionNuevoPedido));
        fila2.add(new JButton(accionAgregarProducto));
        fila2.add(new JButton(accionActualizarEstado));
        fila2.add(new JButton(accionVerTicket));
        fila2.add(new JButton(accionEliminarPedido));

        JPanel panelControles = new JPanel(new GridLayout(2, 1));
        panelControles.add(fila1);
        panelControles.add(fila2);
        panel.add(panelControles, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridLayout(1, 4));

        listaClientesPedidos = new JList<>(clientesModel);
        listaProductosPedidos = new JList<>(productosModel);

        JPanel colClientes = new JPanel(new BorderLayout());
        colClientes.add(new JLabel("Clientes"), BorderLayout.NORTH);
        colClientes.add(new JScrollPane(listaClientesPedidos), BorderLayout.CENTER);

        JPanel colProductos = new JPanel(new BorderLayout());
        colProductos.add(new JLabel("Productos"), BorderLayout.NORTH);
        colProductos.add(new JScrollPane(listaProductosPedidos), BorderLayout.CENTER);

        JPanel colPedidos = new JPanel(new BorderLayout());
        colPedidos.add(new JLabel("Pedidos"), BorderLayout.NORTH);
        colPedidos.add(new JScrollPane(listaPedidos), BorderLayout.CENTER);

        JPanel colDetalle = new JPanel(new BorderLayout());
        colDetalle.add(new JLabel("Detalle del pedido"), BorderLayout.NORTH);
        colDetalle.add(new JScrollPane(listaItemsPedido), BorderLayout.CENTER);
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD));
        totalPanel.add(lblTotal);
        colDetalle.add(totalPanel, BorderLayout.SOUTH);

        panelCentral.add(colClientes);
        panelCentral.add(colProductos);
        panelCentral.add(colPedidos);
        panelCentral.add(colDetalle);

        panel.add(panelCentral, BorderLayout.CENTER);

        listaPedidos.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    Pedido p = listaPedidos.getSelectedValue();
                    actualizarDetallePedido(p);
                    if (p != null) comboEstado.setSelectedItem(p.getEstado());
                    actualizarHabilitacionAcciones();
                }
            }
        });

        comboEstado.addActionListener(e -> actualizarHabilitacionAcciones());
        return panel;
    }

    private Integer solicitarCantidad() {
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
        int r = JOptionPane.showConfirmDialog(this, spinner, "Cantidad", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (r == JOptionPane.OK_OPTION) return (Integer) spinner.getValue();
        return null;
    }

    private void refrescarPedidoEnLista(Pedido pedido) {
        int index = pedidosModel.indexOf(pedido);
        if (index >= 0) pedidosModel.setElementAt(pedido, index);
    }

    private void actualizarDetallePedido(Pedido pedido) {
        pedidoItemsModel.clear();
        if (pedido != null) {
            for (ItemPedido it : pedido.getItems()) pedidoItemsModel.addElement(it);
            lblTotal.setText(String.format("TOTAL: $%.2f", pedido.calcularTotal()));
        } else {
            lblTotal.setText("TOTAL: $0.00");
        }
    }

    private void actualizarHabilitacionAcciones() {
        Pedido p = listaPedidos.getSelectedValue();
        boolean hay = p != null;
        boolean editable = hay && p.getEstado() != EstadoPedido.ENTREGADO;
        accionAgregarProducto.setEnabled(editable);
        accionActualizarEstado.setEnabled(hay);
        accionVerTicket.setEnabled(hay);
        accionEliminarPedido.setEnabled(hay);
    }

    private void mostrarTicket(Pedido pedido) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== TICKET DE PEDIDO ===\n\n");
        sb.append("Pedido #").append(pedido.getNumeroPedido()).append("\n");
        sb.append("Cliente: ").append(pedido.getCliente().getNombre()).append("\n");
        sb.append("Teléfono: ").append(pedido.getCliente().getTelefono()).append("\n");
        sb.append("Empleado: ").append(pedido.getEmpleado()).append("\n");
        sb.append("Estado: ").append(pedido.getEstado()).append("\n");
        sb.append("Fecha: ").append(new java.util.Date()).append("\n\n");
        sb.append("PRODUCTOS:\n");
        sb.append("----------------------------------------\n");

        if (pedido.getItems().isEmpty()) {
            sb.append("(Sin productos)\n");
        } else {
            for (ItemPedido item : pedido.getItems()) {
                sb.append(String.format("%-20s x%-3d $%6.2f\n",
                        item.getProducto().getNombre(),
                        item.getCantidad(),
                        item.getSubtotal()));
            }
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format("TOTAL: $%.2f\n", pedido.calcularTotal()));
        sb.append("========================================");

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Ticket de Pedido", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) { }
        SwingUtilities.invokeLater(CafeteriaApp::new);
    }
}

package Vista;

import Controlador.UsuarioDAO;
import Controlador.CategoriaDAO;
import Controlador.TicketDAO;
import Controlador.EstadoDAO;
import Modelo.Ticket;
import Modelo.Estado;
import Modelo.Categoria;
import Modelo.Usuario;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Menú CRUD mejorado con diseño moderno
 * Sistema de Gestión de Incidentes TI / Help Desk
 */
public class CRUDMenuMejorado extends JFrame {
    
    // Colores del tema
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_SECONDARY = new Color(52, 73, 94);
    private static final Color COLOR_ACCENT = new Color(46, 204, 113);
    private static final Color COLOR_DANGER = new Color(231, 76, 60);
    private static final Color COLOR_WARNING = new Color(243, 156, 18);
    private static final Color COLOR_BACKGROUND = new Color(236, 240, 241);
    private static final Color COLOR_TEXT = new Color(44, 62, 80);
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    private EstadoDAO estadoDAO = new EstadoDAO();
    private TicketDAO ticketDAO = new TicketDAO();

    public CRUDMenuMejorado() {
        configurarVentana();
        construirInterfaz();
    }
    
    private void configurarVentana() {
        setTitle("Gestión CRUD - StayKonnect Help Desk");
        setSize(1000, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Configurar Look and Feel
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Usar predeterminado
        }
    }
    
    private void construirInterfaz() {
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(COLOR_BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = crearHeader();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Pestañas con estilo
        JTabbedPane tabbedPane = crearTabbedPane();
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel crearHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_SECONDARY);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel lblTitulo = new JLabel("Gestión CRUD - Sistema Help Desk");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        
        // Subtítulo
        JLabel lblSubtitulo = new JLabel("Administración de Usuarios, Categorías, Estados y Tickets");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(189, 195, 199));
        
        JPanel textoPanel = new JPanel();
        textoPanel.setLayout(new BoxLayout(textoPanel, BoxLayout.Y_AXIS));
        textoPanel.setBackground(COLOR_SECONDARY);
        textoPanel.add(lblTitulo);
        textoPanel.add(Box.createVerticalStrut(5));
        textoPanel.add(lblSubtitulo);
        
        headerPanel.add(textoPanel, BorderLayout.WEST);
        
        return headerPanel;
    }
    
    private JTabbedPane crearTabbedPane() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabbedPane.setBackground(Color.WHITE);
        
        // Pestaña Usuarios
        tabbedPane.addTab("Usuarios", crearPanelCRUD("Usuario", 
            new String[]{"ID", "Nombre", "Email", "Rol"},
            new CRUDOperations<Usuario>() {
                @Override
                public void insertar(Usuario obj) { usuarioDAO.insertar(obj); }
                @Override
                public List<Usuario> obtenerTodos() { return usuarioDAO.obtenerTodos(); }
                @Override
                public Usuario obtenerPorId(int id) { return usuarioDAO.obtenerPorId(id); }
                @Override
                public void actualizar(Usuario obj) { usuarioDAO.actualizar(obj); }
                @Override
                public void eliminar(int id) { usuarioDAO.eliminar(id); }
                @Override
                public Usuario crearObjetoDesdeFormulario() { return mostrarFormularioUsuario(null); }
                @Override
                public Usuario crearObjetoDesdeFormulario(Usuario existente) { return mostrarFormularioUsuario(existente); }
                @Override
                public Object[] toTableRow(Usuario obj) { 
                    return new Object[]{obj.getIdUsuario(), obj.getNombre(), obj.getEmail(), obj.getRol()}; 
                }
                @Override
                public int getId(Usuario obj) { return obj.getIdUsuario(); }
            }
        ));

        // Pestaña Categorías
        tabbedPane.addTab("Categorías", crearPanelCRUD("Categoría",
            new String[]{"ID", "Nombre"},
            new CRUDOperations<Categoria>() {
                @Override
                public void insertar(Categoria obj) { categoriaDAO.insertar(obj); }
                @Override
                public List<Categoria> obtenerTodos() { return categoriaDAO.obtenerTodos(); }
                @Override
                public Categoria obtenerPorId(int id) { return categoriaDAO.obtenerPorId(id); }
                @Override
                public void actualizar(Categoria obj) { categoriaDAO.actualizar(obj); }
                @Override
                public void eliminar(int id) { categoriaDAO.eliminar(id); }
                @Override
                public Categoria crearObjetoDesdeFormulario() { return mostrarFormularioCategoria(null); }
                @Override
                public Categoria crearObjetoDesdeFormulario(Categoria existente) { return mostrarFormularioCategoria(existente); }
                @Override
                public Object[] toTableRow(Categoria obj) { 
                    return new Object[]{obj.getIdCategoria(), obj.getNombre()}; 
                }
                @Override
                public int getId(Categoria obj) { return obj.getIdCategoria(); }
            }
        ));

        // Pestaña Estados
        tabbedPane.addTab("🏷️ Estados", crearPanelCRUD("Estado",
            new String[]{"ID", "Nombre"},
            new CRUDOperations<Estado>() {
                @Override
                public void insertar(Estado obj) { estadoDAO.insertar(obj); }
                @Override
                public List<Estado> obtenerTodos() { return estadoDAO.obtenerTodos(); }
                @Override
                public Estado obtenerPorId(int id) { return estadoDAO.obtenerPorId(id); }
                @Override
                public void actualizar(Estado obj) { estadoDAO.actualizar(obj); }
                @Override
                public void eliminar(int id) { estadoDAO.eliminar(id); }
                @Override
                public Estado crearObjetoDesdeFormulario() { return mostrarFormularioEstado(null); }
                @Override
                public Estado crearObjetoDesdeFormulario(Estado existente) { return mostrarFormularioEstado(existente); }
                @Override
                public Object[] toTableRow(Estado obj) { 
                    return new Object[]{obj.getIdEstado(), obj.getNombre()}; 
                }
                @Override
                public int getId(Estado obj) { return obj.getIdEstado(); }
            }
        ));

        // Pestaña Tickets
        tabbedPane.addTab("Tickets", crearPanelCRUD("Ticket",
            new String[]{"ID", "Título", "Usuario", "Técnico", "Categoría", "Estado"},
            new CRUDOperations<Ticket>() {
                @Override
                public void insertar(Ticket obj) { ticketDAO.insertar(obj); }
                @Override
                public List<Ticket> obtenerTodos() { return ticketDAO.obtenerTodos(); }
                @Override
                public Ticket obtenerPorId(int id) { return ticketDAO.obtenerPorId(id); }
                @Override
                public void actualizar(Ticket obj) { ticketDAO.actualizar(obj); }
                @Override
                public void eliminar(int id) { ticketDAO.eliminar(id); }
                @Override
                public Ticket crearObjetoDesdeFormulario() { return mostrarFormularioTicket(null); }
                @Override
                public Ticket crearObjetoDesdeFormulario(Ticket existente) { return mostrarFormularioTicket(existente); }
                @Override
                public Object[] toTableRow(Ticket obj) { 
                    return new Object[]{
                        obj.getIdTicket(), 
                        obj.getTitulo(), 
                        obj.getIdUsuario(),
                        obj.getIdTecnico() != null ? obj.getIdTecnico() : "Sin asignar",
                        obj.getIdCategoria(),
                        obj.getIdEstado()
                    }; 
                }
                @Override
                public int getId(Ticket obj) { return obj.getIdTicket(); }
            }
        ));
        
        return tabbedPane;
    }

    private <T> JPanel crearPanelCRUD(String entidad, String[] columnNames, CRUDOperations<T> ops) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(COLOR_BACKGROUND);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // ========== TABLA ==========
        DefaultTableModel modeloTabla = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabla no editable directamente
            }
        };
        
        JTable tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(30);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setGridColor(new Color(189, 195, 199));
        tabla.setSelectionBackground(COLOR_PRIMARY);
        tabla.setSelectionForeground(Color.WHITE);
        
        // Header de tabla estilizado
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(COLOR_SECONDARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        // Panel para tabla con título
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(COLOR_BACKGROUND);
        
        // Título y contador
        JPanel tableTitlePanel = new JPanel(new BorderLayout());
        tableTitlePanel.setBackground(Color.WHITE);
        tableTitlePanel.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        
        JLabel lblTituloTabla = new JLabel("Lista de " + entidad + "s");
        lblTituloTabla.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTituloTabla.setForeground(COLOR_TEXT);
        
        JLabel lblContador = new JLabel("0 registros");
        lblContador.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblContador.setForeground(COLOR_PRIMARY);
        
        tableTitlePanel.add(lblTituloTabla, BorderLayout.WEST);
        tableTitlePanel.add(lblContador, BorderLayout.EAST);
        
        tablePanel.add(tableTitlePanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        panel.add(tablePanel, BorderLayout.CENTER);

        // ========== PANEL DE BOTONES ==========
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(new CompoundBorder(
            new MatteBorder(2, 0, 0, 0, new Color(189, 195, 199)),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        JButton btnCrear = crearBoton("Crear", COLOR_ACCENT);
        JButton btnActualizar = crearBoton("Editar", COLOR_PRIMARY);
        JButton btnEliminar = crearBoton("Eliminar", COLOR_DANGER);
        JButton btnRefrescar = crearBoton("Actualizar Lista", COLOR_SECONDARY);
        
        panelBotones.add(btnCrear);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(Box.createHorizontalStrut(20));
        panelBotones.add(btnRefrescar);
        
        panel.add(panelBotones, BorderLayout.SOUTH);

        // ========== LISTENERS ==========
        btnCrear.addActionListener(e -> {
            T obj = ops.crearObjetoDesdeFormulario();
            if (obj != null) {
                ops.insertar(obj);
                mostrarMensajeExito(entidad + " creado exitosamente");
                refrescarTabla(modeloTabla, ops, lblContador);
            }
        });

        btnRefrescar.addActionListener(e -> refrescarTabla(modeloTabla, ops, lblContador));

        btnActualizar.addActionListener(e -> {
            int selectedRow = tabla.getSelectedRow();
            if (selectedRow >= 0) {
                List<T> lista = ops.obtenerTodos();
                T obj = lista.get(selectedRow);
                T updated = ops.crearObjetoDesdeFormulario(obj);
                if (updated != null) {
                    ops.actualizar(updated);
                    mostrarMensajeExito(entidad + " actualizado exitosamente");
                    refrescarTabla(modeloTabla, ops, lblContador);
                }
            } else {
                mostrarMensajeAdvertencia("Por favor, seleccione un " + entidad + " de la tabla");
            }
        });

        btnEliminar.addActionListener(e -> {
            int selectedRow = tabla.getSelectedRow();
            if (selectedRow >= 0) {
                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro de eliminar este " + entidad + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );
                
                if (confirm == JOptionPane.YES_OPTION) {
                    List<T> lista = ops.obtenerTodos();
                    T obj = lista.get(selectedRow);
                    int id = ops.getId(obj);
                    ops.eliminar(id);
                    mostrarMensajeExito(entidad + " eliminado exitosamente");
                    refrescarTabla(modeloTabla, ops, lblContador);
                }
            } else {
                mostrarMensajeAdvertencia("Por favor, seleccione un " + entidad + " de la tabla");
            }
        });

        // Cargar datos iniciales
        refrescarTabla(modeloTabla, ops, lblContador);

        return panel;
    }
    
    private <T> void refrescarTabla(DefaultTableModel modelo, CRUDOperations<T> ops, JLabel lblContador) {
        modelo.setRowCount(0);
        List<T> lista = ops.obtenerTodos();
        for (T obj : lista) {
            modelo.addRow(ops.toTableRow(obj));
        }
        lblContador.setText(lista.size() + " registro" + (lista.size() != 1 ? "s" : ""));
    }
    
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(new EmptyBorder(8, 15, 8, 15));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }
    
    private void mostrarMensajeExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarMensajeAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }

    // ========== FORMULARIOS ==========
    
    private Usuario mostrarFormularioUsuario(Usuario existente) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField txtNombre = crearCampoTexto(existente != null ? existente.getNombre() : "");
        JTextField txtEmail = crearCampoTexto(existente != null ? existente.getEmail() : "");
        JTextField txtRol = crearCampoTexto(existente != null ? existente.getRol() : "");
        
        agregarCampoFormulario(panel, gbc, 0, "Nombre:", txtNombre);
        agregarCampoFormulario(panel, gbc, 1, "Email:", txtEmail);
        agregarCampoFormulario(panel, gbc, 2, "Rol:", txtRol);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            (existente != null ? "Editar" : "Crear") + " Usuario", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            
        if (result == JOptionPane.OK_OPTION) {
            return new Usuario(
                existente != null ? existente.getIdUsuario() : 0, 
                txtNombre.getText(), 
                txtEmail.getText(), 
                txtRol.getText()
            );
        }
        return null;
    }

    private Categoria mostrarFormularioCategoria(Categoria existente) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField txtNombre = crearCampoTexto(existente != null ? existente.getNombre() : "");
        agregarCampoFormulario(panel, gbc, 0, "Nombre:", txtNombre);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            (existente != null ? "Editar" : "Crear") + " Categoría", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            
        if (result == JOptionPane.OK_OPTION) {
            return new Categoria(
                existente != null ? existente.getIdCategoria() : 0, 
                txtNombre.getText()
            );
        }
        return null;
    }

    private Estado mostrarFormularioEstado(Estado existente) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField txtNombre = crearCampoTexto(existente != null ? existente.getNombre() : "");
        agregarCampoFormulario(panel, gbc, 0, "Nombre:", txtNombre);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            (existente != null ? "Editar" : "Crear") + " Estado", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            
        if (result == JOptionPane.OK_OPTION) {
            return new Estado(
                existente != null ? existente.getIdEstado() : 0, 
                txtNombre.getText()
            );
        }
        return null;
    }

    private Ticket mostrarFormularioTicket(Ticket existente) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField txtTitulo = crearCampoTexto(existente != null ? existente.getTitulo() : "");
        JTextArea txtDescripcion = new JTextArea(existente != null ? existente.getDescripcion() : "", 3, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDesc = new JScrollPane(txtDescripcion);
        
        JTextField txtIdUsuario = crearCampoTexto(existente != null ? String.valueOf(existente.getIdUsuario()) : "");
        JTextField txtIdTecnico = crearCampoTexto(existente != null && existente.getIdTecnico() != null ? String.valueOf(existente.getIdTecnico()) : "");
        JTextField txtIdCategoria = crearCampoTexto(existente != null ? String.valueOf(existente.getIdCategoria()) : "");
        JTextField txtIdEstado = crearCampoTexto(existente != null ? String.valueOf(existente.getIdEstado()) : "");
        
        int row = 0;
        agregarCampoFormulario(panel, gbc, row++, "Título:", txtTitulo);
        agregarCampoFormulario(panel, gbc, row++, "Descripción:", scrollDesc);
        agregarCampoFormulario(panel, gbc, row++, "ID Usuario:", txtIdUsuario);
        agregarCampoFormulario(panel, gbc, row++, "ID Técnico:", txtIdTecnico);
        agregarCampoFormulario(panel, gbc, row++, "ID Categoría:", txtIdCategoria);
        agregarCampoFormulario(panel, gbc, row++, "ID Estado:", txtIdEstado);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            (existente != null ? "Editar" : "Crear") + " Ticket", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            
        if (result == JOptionPane.OK_OPTION) {
            try {
                int idUsuario = Integer.parseInt(txtIdUsuario.getText());
                Integer idTecnico = txtIdTecnico.getText().isEmpty() ? null : Integer.parseInt(txtIdTecnico.getText());
                int idCategoria = Integer.parseInt(txtIdCategoria.getText());
                int idEstado = Integer.parseInt(txtIdEstado.getText());
                
                return new Ticket(
                    existente != null ? existente.getIdTicket() : 0, 
                    txtTitulo.getText(), 
                    txtDescripcion.getText(), 
                    null,
                    idUsuario, 
                    idTecnico, 
                    idCategoria, 
                    idEstado
                );
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Los IDs deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }
    
    private JTextField crearCampoTexto(String texto) {
        JTextField field = new JTextField(texto, 20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return field;
    }
    
    private void agregarCampoFormulario(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent component) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(lbl, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(component, gbc);
    }

    // Interfaz para operaciones CRUD genéricas
    private interface CRUDOperations<T> {
        void insertar(T obj);
        List<T> obtenerTodos();
        T obtenerPorId(int id);
        void actualizar(T obj);
        void eliminar(int id);
        T crearObjetoDesdeFormulario();
        T crearObjetoDesdeFormulario(T existente);
        Object[] toTableRow(T obj);
        int getId(T obj);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CRUDMenuMejorado().setVisible(true);
        });
    }
}

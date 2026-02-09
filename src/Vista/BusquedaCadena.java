package Vista;

import Controlador.GestorBusqueda;
import Modelo.Articulo;
import Modelo.CadenaBusqueda;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Ventana de búsqueda de artículos por cadena - VERSIÓN MEJORADA
 * Sistema de Gestión de Incidentes TI / Help Desk
 * @author jordi
 */
public class BusquedaCadena extends JFrame {
    
    // Colores del tema moderno
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);      // Azul profesional
    private static final Color COLOR_SECONDARY = new Color(52, 73, 94);      // Azul oscuro
    private static final Color COLOR_ACCENT = new Color(46, 204, 113);       // Verde
    private static final Color COLOR_BACKGROUND = new Color(236, 240, 241);  // Gris claro
    private static final Color COLOR_TEXT = new Color(44, 62, 80);           // Texto oscuro
    private static final Color COLOR_HOVER = new Color(52, 152, 219);        // Azul hover
    
    private GestorBusqueda gestor;
    private JComboBox<String> comboCadenas;
    private JList<String> listaArticulos;
    private DefaultListModel<String> modeloLista;
    private JLabel lblContador;
    private JLabel lblTitulo;
    
    public BusquedaCadena() {
        // Configurar Look and Feel moderno
        configurarLookAndFeel();
        
        gestor = new GestorBusqueda();
        gestor.cargarCadena();
        gestor.cargarArticulos();
        
        // Configuración de la ventana principal
        setTitle("Sistema Help Desk - Búsqueda de Artículos");
        setSize(800, 600);
        setMinimumSize(new Dimension(700, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        
        // Panel principal con margen
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(COLOR_BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // ========== PANEL SUPERIOR: HEADER ==========
        JPanel headerPanel = crearPanelHeader();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // ========== PANEL CENTRAL: BÚSQUEDA Y RESULTADOS ==========
        JPanel centerPanel = crearPanelCentro();
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // ========== PANEL INFERIOR: ACCIONES ==========
        JPanel bottomPanel = crearPanelInferior();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Cargar primera cadena por defecto
        if (comboCadenas.getItemCount() > 0) {
            comboCadenas.setSelectedIndex(0);
        }
    }
    
    /**
     * Crea el panel de cabecera con título y descripción
     */
    private JPanel crearPanelHeader() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_PRIMARY, 3),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Título principal
        lblTitulo = new JLabel("Búsqueda de Artículos Científicos");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_PRIMARY);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Subtítulo
        JLabel lblSubtitulo = new JLabel("Sistema de Gestión de Incidentes TI - Help Desk");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(COLOR_TEXT);
        lblSubtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        headerPanel.add(lblTitulo);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(lblSubtitulo);
        
        return headerPanel;
    }
    
    /**
     * Crea el panel central con selector de cadenas y lista de artículos
     */
    private JPanel crearPanelCentro() {
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(COLOR_BACKGROUND);
        
        // ===== PANEL SELECTOR DE CADENAS =====
        JPanel selectorPanel = new JPanel(new BorderLayout(10, 10));
        selectorPanel.setBackground(Color.WHITE);
        selectorPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        // Label del selector
        JLabel lblSelector = new JLabel("Seleccione una cadena de búsqueda:");
        lblSelector.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSelector.setForeground(COLOR_TEXT);
        
        // ComboBox mejorado
        comboCadenas = new JComboBox<>();
        comboCadenas.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboCadenas.setBackground(Color.WHITE);
        comboCadenas.setForeground(COLOR_TEXT);
        comboCadenas.setBorder(new LineBorder(COLOR_PRIMARY, 2));
        comboCadenas.setPreferredSize(new Dimension(0, 35));
        
        // Cargar cadenas en el combo
        for (int i = 0; i < gestor.cadenas.size(); i++) {
            CadenaBusqueda cadena = gestor.cadenas.get(i);
            String texto = String.format("Búsqueda %d: %s (%d artículos)", 
                i + 1, 
                cadena.getCadena().length() > 60 ? cadena.getCadena().substring(0, 60) + "..." : cadena.getCadena(),
                cadena.getCantidad()
            );
            comboCadenas.addItem(texto);
        }
        
        selectorPanel.add(lblSelector, BorderLayout.NORTH);
        selectorPanel.add(comboCadenas, BorderLayout.CENTER);
        
        // ===== PANEL LISTA DE ARTÍCULOS =====
        JPanel listaPanel = new JPanel(new BorderLayout(5, 5));
        listaPanel.setBackground(COLOR_BACKGROUND);
        
        // Header de la lista
        JPanel listaHeader = new JPanel(new BorderLayout());
        listaHeader.setBackground(COLOR_SECONDARY);
        listaHeader.setBorder(new EmptyBorder(10, 15, 10, 15));
        
        JLabel lblListaTitulo = new JLabel("Artículos Encontrados");
        lblListaTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblListaTitulo.setForeground(Color.WHITE);
        
        lblContador = new JLabel("0 artículos");
        lblContador.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblContador.setForeground(new Color(189, 195, 199));
        
        listaHeader.add(lblListaTitulo, BorderLayout.WEST);
        listaHeader.add(lblContador, BorderLayout.EAST);
        
        // Lista de artículos mejorada
        modeloLista = new DefaultListModel<>();
        listaArticulos = new JList<>(modeloLista);
        listaArticulos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        listaArticulos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaArticulos.setBackground(Color.WHITE);
        listaArticulos.setForeground(COLOR_TEXT);
        listaArticulos.setSelectionBackground(COLOR_HOVER);
        listaArticulos.setSelectionForeground(Color.WHITE);
        listaArticulos.setBorder(new EmptyBorder(5, 10, 5, 10));
        listaArticulos.setFixedCellHeight(40);
        
        // Renderer personalizado para la lista
        listaArticulos.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
                
                label.setText(" " + value.toString());
                label.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 0, 1, 0, new Color(236, 240, 241)),
                    new EmptyBorder(5, 10, 5, 10)
                ));
                
                if (isSelected) {
                    label.setBackground(COLOR_HOVER);
                    label.setForeground(Color.WHITE);
                } else {
                    label.setBackground(Color.WHITE);
                    label.setForeground(COLOR_TEXT);
                }
                
                return label;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(listaArticulos);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        listaPanel.add(listaHeader, BorderLayout.NORTH);
        listaPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Agregar todo al panel central
        centerPanel.add(selectorPanel, BorderLayout.NORTH);
        centerPanel.add(listaPanel, BorderLayout.CENTER);
        
        // ===== LISTENERS =====
        configurarListeners();
        
        return centerPanel;
    }
    
    /**
     * Crea el panel inferior con botones de acción
     */
    private JPanel crearPanelInferior() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(2, 0, 0, 0, new Color(189, 195, 199)),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        // Botón Ver Detalle
        JButton btnDetalle = crearBoton("Ver detalle",COLOR_PRIMARY, true);
        btnDetalle.addActionListener(e -> verDetalleArticulo());
        
        // Botón Gestionar CRUD
        JButton btnCRUD = crearBoton("Gestionar CRUD", COLOR_ACCENT, false);
        btnCRUD.addActionListener(e -> abrirCRUD());
        
        // Botón Salir
        JButton btnSalir = crearBoton("Salir", new Color(231, 76, 60), false);
        btnSalir.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro que desea salir?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        
        bottomPanel.add(btnDetalle);
        bottomPanel.add(btnCRUD);
        bottomPanel.add(btnSalir);
        
        return bottomPanel;
    }
    
    /**
     * Crea un botón estilizado
     */
    private JButton crearBoton(String texto, Color color, boolean principal) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", principal ? Font.BOLD : Font.PLAIN, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efecto hover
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
    
    /**
     * Configura los listeners de los componentes
     */
    private void configurarListeners() {
        // Listener del combo: actualizar lista de artículos
        comboCadenas.addActionListener(e -> actualizarListaArticulos());
        
        // Listener de la lista: doble clic para ver detalle
        listaArticulos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Doble clic
                    verDetalleArticulo();
                }
            }
        });
        
        // Listener de tecla Enter en la lista
        listaArticulos.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    verDetalleArticulo();
                }
            }
        });
    }
    
    /**
     * Actualiza la lista de artículos según la cadena seleccionada
     */
    private void actualizarListaArticulos() {
        int selectedIndex = comboCadenas.getSelectedIndex();
        if (selectedIndex >= 0) {
            int cadenaId = selectedIndex + 1;
            List<Articulo> articulosFiltrados = gestor.getArticulosPorCadena(cadenaId);
            
            modeloLista.clear();
            for (Articulo art : articulosFiltrados) {
                modeloLista.addElement(art.getTitulo());
            }
            
            // Actualizar contador
            lblContador.setText(articulosFiltrados.size() + " artículos");
        }
    }
    
    /**
     * Abre la ventana de detalle del artículo seleccionado
     */
    private void verDetalleArticulo() {
        int selectedIndex = listaArticulos.getSelectedIndex();
        if (selectedIndex >= 0) {
            int cadenaId = comboCadenas.getSelectedIndex() + 1;
            List<Articulo> articulosFiltrados = gestor.getArticulosPorCadena(cadenaId);
            Articulo articuloSeleccionado = articulosFiltrados.get(selectedIndex);
            new DetalleArticulo(articuloSeleccionado).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Por favor, seleccione un artículo de la lista.",
                "Sin selección",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }
    
    /**
     * Abre la ventana del CRUD
     */
    private void abrirCRUD() {
        new CRUDMenuMejorado().setVisible(true);
    }
    
    /**
     * Configura el Look and Feel del sistema
     */
    private void configurarLookAndFeel() {
        try {
            // Intentar usar Nimbus (Look and Feel moderno)
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Si Nimbus no está disponible, usar el predeterminado del sistema
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    /**
     * Método main para ejecutar la aplicación
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BusquedaCadena().setVisible(true);
        });
    }
}
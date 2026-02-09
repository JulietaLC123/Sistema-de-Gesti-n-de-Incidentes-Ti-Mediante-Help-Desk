package Vista;

import Modelo.Articulo;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Ventana de detalle de artículo científico - VERSIÓN MEJORADA
 * Sistema de Gestión de Incidentes TI / Help Desk
 * @author jordi
 */
public class DetalleArticulo extends JFrame {
    
    // Colores del tema
    private static final Color COLOR_PRIMARY = new Color(41, 128, 185);
    private static final Color COLOR_SECONDARY = new Color(52, 73, 94);
    private static final Color COLOR_ACCENT = new Color(46, 204, 113);
    private static final Color COLOR_BACKGROUND = new Color(236, 240, 241);
    private static final Color COLOR_TEXT = new Color(44, 62, 80);
    private static final Color COLOR_LABEL = new Color(127, 140, 141);
    
    public DetalleArticulo (Articulo articulo) {
        configurarVentana();
        construirInterfaz(articulo);
    }
    
    /**
     * Configura las propiedades básicas de la ventana
     */
    private void configurarVentana() {
        setTitle("Detalle del Artículo Científico");
        setSize(750, 650);
        setMinimumSize(new Dimension(600, 500));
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
            // Usar predeterminado si falla
        }
    }
    
    /**
     * Construye la interfaz completa de la ventana
     */
    private void construirInterfaz(Articulo articulo) {
        // Panel principal con margen
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(COLOR_BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = crearHeader(articulo);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Contenido con scroll
        JPanel contentPanel = crearContenido(articulo);
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(COLOR_BACKGROUND);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel de botones
        JPanel buttonPanel = crearPanelBotones();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Crea el panel de cabecera con el título del artículo
     */
    private JPanel crearHeader(Articulo articulo) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_PRIMARY);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Icono
        JLabel iconLabel = new JLabel("");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        iconLabel.setBorder(new EmptyBorder(0, 0, 0, 15));
        
        // Título del artículo
        JTextArea titleArea = new JTextArea(articulo.getTitulo());
        titleArea.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleArea.setForeground(Color.WHITE);
        titleArea.setBackground(COLOR_PRIMARY);
        titleArea.setLineWrap(true);
        titleArea.setWrapStyleWord(true);
        titleArea.setEditable(false);
        titleArea.setFocusable(false);
        titleArea.setBorder(null);
        
        headerPanel.add(iconLabel, BorderLayout.WEST);
        headerPanel.add(titleArea, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    /**
     * Crea el panel de contenido con todos los campos del artículo
     */
    private JPanel crearContenido(Articulo articulo) {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(COLOR_BACKGROUND);
        
        // Información bibliográfica
        JPanel infoPanel = crearSeccion("Información Bibliográfica");
        infoPanel.add(crearCampo("Autores", articulo.getAutores(), ""));
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(crearCampo("Fecha de Publicación", articulo.getFechaPublicacion(), ""));
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(crearCampo("Fuente", articulo.getFuente(), ""));
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(crearCampo("Revista", articulo.getRevista(), ""));
        contentPanel.add(infoPanel);
        
        contentPanel.add(Box.createVerticalStrut(15));
        
        // Resumen
        JPanel resumenPanel = crearSeccion("Resumen");
        resumenPanel.add(crearCampoTextoLargo(articulo.getResumen()));
        contentPanel.add(resumenPanel);
        
        contentPanel.add(Box.createVerticalStrut(15));
        
        // Palabras clave
        JPanel palabrasPanel = crearSeccion("Palabras clave");
        palabrasPanel.add(crearCampoPalabrasClave(articulo.getPalabrasClave()));
        contentPanel.add(palabrasPanel);
        
        return contentPanel;
    }
    
    /**
     * Crea una sección con título
     */
    private JPanel crearSeccion(String titulo) {
        JPanel seccionPanel = new JPanel();
        seccionPanel.setLayout(new BoxLayout(seccionPanel, BoxLayout.Y_AXIS));
        seccionPanel.setBackground(Color.WHITE);
        seccionPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        seccionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Título de la sección
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(COLOR_SECONDARY);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTitulo.setBorder(new MatteBorder(0, 0, 2, 0, COLOR_PRIMARY));
        
        seccionPanel.add(lblTitulo);
        seccionPanel.add(Box.createVerticalStrut(15));
        
        return seccionPanel;
    }
    
    /**
     * Crea un campo de información simple
     */
    private JPanel crearCampo(String etiqueta, String valor, String icono) {
        JPanel campoPanel = new JPanel(new BorderLayout(10, 5));
        campoPanel.setBackground(Color.WHITE);
        campoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        
        // Label con icono
        JLabel lblEtiqueta = new JLabel(icono + " " + etiqueta + ":");
        lblEtiqueta.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblEtiqueta.setForeground(COLOR_LABEL);
        
        // Valor
        JTextArea txtValor = new JTextArea(valor);
        txtValor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtValor.setForeground(COLOR_TEXT);
        txtValor.setBackground(new Color(250, 250, 250));
        txtValor.setLineWrap(true);
        txtValor.setWrapStyleWord(true);
        txtValor.setEditable(false);
        txtValor.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        
        campoPanel.add(lblEtiqueta, BorderLayout.NORTH);
        campoPanel.add(txtValor, BorderLayout.CENTER);
        
        return campoPanel;
    }
    
    /**
     * Crea un campo para texto largo (resumen)
     */
    private JComponent crearCampoTextoLargo(String texto) {
        JTextArea txtArea = new JTextArea(texto);
        txtArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtArea.setForeground(COLOR_TEXT);
        txtArea.setBackground(new Color(250, 250, 250));
        txtArea.setLineWrap(true);
        txtArea.setWrapStyleWord(true);
        txtArea.setEditable(false);
        txtArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        txtArea.setRows(6);
        
        JScrollPane scrollPane = new JScrollPane(txtArea);
        scrollPane.setBorder(new LineBorder(new Color(220, 220, 220), 1));
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        
        return scrollPane;
    }
    
    /**
     * Crea el panel de palabras clave con badges
     */
    private JPanel crearCampoPalabrasClave(String palabrasClave) {
        JPanel badgesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        badgesPanel.setBackground(Color.WHITE);
        badgesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        if (palabrasClave != null && !palabrasClave.isEmpty()) {
            String[] palabras = palabrasClave.split(",");
            
            for (String palabra : palabras) {
                JLabel badge = crearBadge(palabra.trim());
                badgesPanel.add(badge);
            }
        } else {
            JLabel lblSinPalabras = new JLabel("No hay palabras clave disponibles");
            lblSinPalabras.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            lblSinPalabras.setForeground(COLOR_LABEL);
            badgesPanel.add(lblSinPalabras);
        }
        
        return badgesPanel;
    }
    
    /**
     * Crea un badge para una palabra clave
     */
    private JLabel crearBadge(String texto) {
        JLabel badge = new JLabel("  " + texto + "  ");
        badge.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        badge.setForeground(COLOR_PRIMARY);
        badge.setBackground(new Color(230, 240, 250));
        badge.setOpaque(true);
        badge.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_PRIMARY, 1),
            new EmptyBorder(4, 10, 4, 10)
        ));
        return badge;
    }
    
    /**
     * Crea el panel de botones inferior
     */
    private JPanel crearPanelBotones() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(2, 0, 0, 0, new Color(189, 195, 199)),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        // Botón Cerrar
        JButton btnCerrar = crearBoton("Cerrar", COLOR_SECONDARY);
        btnCerrar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnCerrar);
        
        return buttonPanel;
    }
    
    /**
     * Crea un botón estilizado
     */
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(new EmptyBorder(10, 25, 10, 25));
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
     * Método main para pruebas
     */

    }

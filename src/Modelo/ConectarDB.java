package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class ConectarDB {
    public Connection conexion;
    public PreparedStatement sentencia;

    public ConectarDB() {
        String dbName = "EspacioBaseDeDatos";  // Nombre de la BD
        String urlSinBD = "jdbc:mysql://localhost:3306";  // Conexión sin BD
        String urlConBD = "jdbc:mysql://localhost:3306/" + dbName;  // Conexión con BD
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Paso 1: Conectar sin especificar BD para crear/verificar la BD
            Connection tempConn = DriverManager.getConnection(urlSinBD, "root", "");
            try (Statement stmt = tempConn.createStatement()) {
                // Crear BD si no existe (insensible a mayúsculas en la mayoría de casos)
                String sqlCreateDB = "CREATE DATABASE IF NOT EXISTS " + dbName;
                stmt.executeUpdate(sqlCreateDB);
                System.out.println("Base de datos '" + dbName + "' creada o verificada.");
            }
            tempConn.close();  // Cerrar conexión temporal
            
            // Paso 2: Conectar a la BD específica
            conexion = DriverManager.getConnection(urlConBD, "root", "");
            
            // Crear tablas si no existen
            crearTablas();
        } catch (ClassNotFoundException e) {
            System.out.println("Error al cargar driver: " + e);
        } catch (SQLException e) {
            System.out.println("Error en la conexión: " + e);
        }
    }

    private void crearTablas() {
        try (Statement stmt = conexion.createStatement()) {
            // Crear tabla usuarios
            String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id_usuario INT AUTO_INCREMENT PRIMARY KEY, " +
                "nombre VARCHAR(100) NOT NULL, " +
                "email VARCHAR(100) NOT NULL UNIQUE, " +
                "rol VARCHAR(100) NOT NULL" +
                ")";
            stmt.executeUpdate(sqlUsuarios);

            // Crear tabla categorias
            String sqlCategorias = "CREATE TABLE IF NOT EXISTS categorias (" +
                "id_categoria INT AUTO_INCREMENT PRIMARY KEY, " +
                "nombre VARCHAR(50) NOT NULL" +
                ")";
            stmt.executeUpdate(sqlCategorias);

            // Crear tabla estados
            String sqlEstados = "CREATE TABLE IF NOT EXISTS estados (" +
                "id_estado INT AUTO_INCREMENT PRIMARY KEY, " +
                "nombre VARCHAR(30) NOT NULL" +
                ")";
            stmt.executeUpdate(sqlEstados);

            // Crear tabla tickets (después de las otras, para las FK)
            String sqlTickets = "CREATE TABLE IF NOT EXISTS tickets (" +
                "id_ticket INT AUTO_INCREMENT PRIMARY KEY, " +
                "titulo VARCHAR(150) NOT NULL, " +
                "descripcion TEXT, " +
                "fecha_creacion DATE DEFAULT CURRENT_TIMESTAMP, " +
                "id_usuario INT, " +
                "id_tecnico INT, " +
                "id_categoria INT, " +
                "id_estado INT, " +
                "FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE, " +
                "FOREIGN KEY (id_tecnico) REFERENCES usuarios(id_usuario) ON DELETE SET NULL, " +
                "FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria) ON DELETE CASCADE, " +
                "FOREIGN KEY (id_estado) REFERENCES estados(id_estado) ON DELETE CASCADE" +
                ")";
            stmt.executeUpdate(sqlTickets);

            System.out.println("Tablas creadas o verificadas exitosamente.");

            // Insertar datos de ejemplo si no existen
            insertarDatosEjemplo();
        } catch (SQLException e) {
            System.out.println("Error al crear tablas: " + e);
        }
    }

private void insertarDatosEjemplo() {
    try (Statement stmt = conexion.createStatement()) {
        // Verificar e insertar Usuarios
        try (ResultSet rsUsuarios = stmt.executeQuery("SELECT COUNT(*) AS count FROM usuarios")) {
            if (rsUsuarios.next() && rsUsuarios.getInt("count") == 0) {
                stmt.executeUpdate("INSERT INTO usuarios (nombre, email, rol) VALUES ('Juan Pérez', 'juan@example.com', 'Admin')");
                stmt.executeUpdate("INSERT INTO usuarios (nombre, email, rol) VALUES ('María García', 'maria@example.com', 'Usuario')");
                stmt.executeUpdate("INSERT INTO usuarios (nombre, email, rol) VALUES ('Carlos López', 'carlos@example.com', 'Técnico')");
                stmt.executeUpdate("INSERT INTO usuarios (nombre, email, rol) VALUES ('Ana Rodríguez', 'ana@example.com', 'Usuario')");
                stmt.executeUpdate("INSERT INTO usuarios (nombre, email, rol) VALUES ('Pedro Martínez', 'pedro@example.com', 'Admin')");
                System.out.println("Datos de ejemplo para Usuarios insertados.");
            } else {
                System.out.println("Usuarios ya existen, omitiendo inserción.");
            }
        }

        // Verificar e insertar Categorías
        try (ResultSet rsCategorias = stmt.executeQuery("SELECT COUNT(*) AS count FROM categorias")) {
            if (rsCategorias.next() && rsCategorias.getInt("count") == 0) {
                stmt.executeUpdate("INSERT INTO categorias (nombre) VALUES ('Hardware')");
                stmt.executeUpdate("INSERT INTO categorias (nombre) VALUES ('Software')");
                stmt.executeUpdate("INSERT INTO categorias (nombre) VALUES ('Redes')");
                stmt.executeUpdate("INSERT INTO categorias (nombre) VALUES ('Seguridad')");
                stmt.executeUpdate("INSERT INTO categorias (nombre) VALUES ('Soporte General')");
                System.out.println("Datos de ejemplo para Categorías insertados.");
            } else {
                System.out.println("Categorías ya existen, omitiendo inserción.");
            }
        }

        // Verificar e insertar Estados
        try (ResultSet rsEstados = stmt.executeQuery("SELECT COUNT(*) AS count FROM estados")) {
            if (rsEstados.next() && rsEstados.getInt("count") == 0) {
                stmt.executeUpdate("INSERT INTO estados (nombre) VALUES ('Abierto')");
                stmt.executeUpdate("INSERT INTO estados (nombre) VALUES ('En Progreso')");
                stmt.executeUpdate("INSERT INTO estados (nombre) VALUES ('Pendiente')");
                stmt.executeUpdate("INSERT INTO estados (nombre) VALUES ('Resuelto')");
                stmt.executeUpdate("INSERT INTO estados (nombre) VALUES ('Cerrado')");
                System.out.println("Datos de ejemplo para Estados insertados.");
            } else {
                System.out.println("Estados ya existen, omitiendo inserción.");
            }
        }

        // Verificar e insertar Tickets (solo si hay suficientes registros en las otras tablas)
        int usuariosCount = 0;
        try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM usuarios")) {
            if (rs.next()) usuariosCount = rs.getInt("count");
        }

        int categoriasCount = 0;
        try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM categorias")) {
            if (rs.next()) categoriasCount = rs.getInt("count");
        }

        int estadosCount = 0;
        try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM estados")) {
            if (rs.next()) estadosCount = rs.getInt("count");
        }

        int ticketsCount = 0;
        try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM tickets")) {
            if (rs.next()) ticketsCount = rs.getInt("count");
        }

        if (ticketsCount == 0 && usuariosCount >= 5 && categoriasCount >= 5 && estadosCount >= 5) {
            // Cambiar id_tecnico a NULL para evitar errores de FK
            stmt.executeUpdate("INSERT INTO tickets (titulo, descripcion, id_usuario, id_tecnico, id_categoria, id_estado) VALUES ('Problema con impresora', 'La impresora no funciona', 1, NULL, 1, 1)");
            stmt.executeUpdate("INSERT INTO tickets (titulo, descripcion, id_usuario, id_tecnico, id_categoria, id_estado) VALUES ('Error en aplicación', 'La app se cierra sola', 2, NULL, 2, 2)");
            stmt.executeUpdate("INSERT INTO tickets (titulo, descripcion, id_usuario, id_tecnico, id_categoria, id_estado) VALUES ('Conexión a internet lenta', 'WiFi muy lento', 4, NULL, 3, 3)");
            stmt.executeUpdate("INSERT INTO tickets (titulo, descripcion, id_usuario, id_tecnico, id_categoria, id_estado) VALUES ('Cuenta hackeada', 'Necesito recuperar acceso', 5, NULL, 4, 1)");
            stmt.executeUpdate("INSERT INTO tickets (titulo, descripcion, id_usuario, id_tecnico, id_categoria, id_estado) VALUES ('Actualización de software', 'Solicitud de actualización', 1, NULL, 2, 4)");
            System.out.println("Datos de ejemplo para Tickets insertados.");
        } else {
            System.out.println("Tickets ya existen o no hay suficientes usuarios/categorías/estados, omitiendo inserción.");
        }
    } catch (SQLException e) {
        System.out.println("Error al insertar datos de ejemplo: " + e);
    }
}

    public Connection getConexion() {
        return conexion;
    }

    public void setConexion(Connection conexion) {
        this.conexion = conexion;
    }
}
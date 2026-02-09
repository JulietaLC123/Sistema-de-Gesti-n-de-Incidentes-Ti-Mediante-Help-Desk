/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ConectarDB;
import Modelo.Estado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstadoDAO {
    private ConectarDB conectarDB;

    public EstadoDAO() {
        this.conectarDB = new ConectarDB();
    }

    public void insertar(Estado estado) {
        String sql = "INSERT INTO estados (nombre) VALUES (?)";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, estado.getNombre());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar estado: " + e);
        }
    }

    public void actualizar(Estado estado) {
        String sql = "UPDATE estados SET nombre = ? WHERE id_estado = ?";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, estado.getNombre());
            ps.setInt(2, estado.getIdEstado());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar estado: " + e);
        }
    }

    public void eliminar(int idEstado) {
        String sql = "DELETE FROM estados WHERE id_estado = ?";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idEstado);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar estado: " + e);
        }
    }

    public Estado obtenerPorId(int idEstado) {
        String sql = "SELECT * FROM estados WHERE id_estado = ?";
        Estado estado = null;
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idEstado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                estado = new Estado(rs.getInt("id_estado"), rs.getString("nombre"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener estado: " + e);
        }
        return estado;
    }

    public List<Estado> obtenerTodos() {
        String sql = "SELECT * FROM estados";
        List<Estado> estados = new ArrayList<>();
        try (Statement stmt = conectarDB.getConexion().createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                estados.add(new Estado(rs.getInt("id_estado"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener estados: " + e);
        }
        return estados;
    }
}
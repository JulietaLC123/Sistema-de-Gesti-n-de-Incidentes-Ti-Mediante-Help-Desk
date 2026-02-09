/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Modelo.ConectarDB;
import Modelo.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    private ConectarDB conectarDB;

    public CategoriaDAO() {
        this.conectarDB = new ConectarDB();
    }

    public void insertar(Categoria categoria) {
        String sql = "INSERT INTO categorias (nombre) VALUES (?)";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, categoria.getNombre());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar categoria: " + e);
        }
    }

    public void actualizar(Categoria categoria) {
        String sql = "UPDATE categorias SET nombre = ? WHERE id_categoria = ?";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, categoria.getNombre());
            ps.setInt(2, categoria.getIdCategoria());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar categoria: " + e);
        }
    }

    public void eliminar(int idCategoria) {
        String sql = "DELETE FROM categorias WHERE id_categoria = ?";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar categoria: " + e);
        }
    }

    public Categoria obtenerPorId(int idCategoria) {
        String sql = "SELECT * FROM categorias WHERE id_categoria = ?";
        Categoria categoria = null;
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                categoria = new Categoria(rs.getInt("id_categoria"), rs.getString("nombre"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener categoria: " + e);
        }
        return categoria;
    }

    public List<Categoria> obtenerTodos() {
        String sql = "SELECT * FROM categorias";
        List<Categoria> categorias = new ArrayList<>();
        try (Statement stmt = conectarDB.getConexion().createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                categorias.add(new Categoria(rs.getInt("id_categoria"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener categorias: " + e);
        }
        return categorias;
    }
}

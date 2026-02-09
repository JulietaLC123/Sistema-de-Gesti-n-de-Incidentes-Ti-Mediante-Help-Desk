/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ConectarDB;
import Modelo.Ticket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    private ConectarDB conectarDB;

    public TicketDAO() {
        this.conectarDB = new ConectarDB();
    }

    public void insertar(Ticket ticket) {
        String sql = "INSERT INTO tickets (titulo, descripcion, id_usuario, id_tecnico, id_categoria, id_estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, ticket.getTitulo());
            ps.setString(2, ticket.getDescripcion());
            ps.setInt(3, ticket.getIdUsuario());
            if (ticket.getIdTecnico() != null) {
                ps.setInt(4, ticket.getIdTecnico());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            ps.setInt(5, ticket.getIdCategoria());
            ps.setInt(6, ticket.getIdEstado());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar ticket: " + e);
        }
    }

    public void actualizar(Ticket ticket) {
        String sql = "UPDATE tickets SET titulo = ?, descripcion = ?, id_usuario = ?, id_tecnico = ?, id_categoria = ?, id_estado = ? WHERE id_ticket = ?";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setString(1, ticket.getTitulo());
            ps.setString(2, ticket.getDescripcion());
            ps.setInt(3, ticket.getIdUsuario());
            if (ticket.getIdTecnico() != null) {
                ps.setInt(4, ticket.getIdTecnico());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            ps.setInt(5, ticket.getIdCategoria());
            ps.setInt(6, ticket.getIdEstado());
            ps.setInt(7, ticket.getIdTicket());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar ticket: " + e);
        }
    }

    public void eliminar(int idTicket) {
        String sql = "DELETE FROM tickets WHERE id_ticket = ?";
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idTicket);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar ticket: " + e);
        }
    }

    public Ticket obtenerPorId(int idTicket) {
        String sql = "SELECT * FROM tickets WHERE id_ticket = ?";
        Ticket ticket = null;
        try (PreparedStatement ps = conectarDB.getConexion().prepareStatement(sql)) {
            ps.setInt(1, idTicket);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ticket = new Ticket(
                    rs.getInt("id_ticket"),
                    rs.getString("titulo"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_creacion"),
                    rs.getInt("id_usuario"),
                    rs.getObject("id_tecnico") != null ? rs.getInt("id_tecnico") : null,
                    rs.getInt("id_categoria"),
                    rs.getInt("id_estado")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener ticket: " + e);
        }
        return ticket;
    }

    public List<Ticket> obtenerTodos() {
        String sql = "SELECT * FROM tickets";
        List<Ticket> tickets = new ArrayList<>();
        try (Statement stmt = conectarDB.getConexion().createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                tickets.add(new Ticket(
                    rs.getInt("id_ticket"),
                    rs.getString("titulo"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_creacion"),
                    rs.getInt("id_usuario"),
                    rs.getObject("id_tecnico") != null ? rs.getInt("id_tecnico") : null,
                    rs.getInt("id_categoria"),
                    rs.getInt("id_estado")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener tickets: " + e);
        }
        return tickets;
    }}
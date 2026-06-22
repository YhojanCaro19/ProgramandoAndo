package Guia2.Inventario.Controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import ConexionDB.ConexionDB;

public class ProductoControlador {

    public void agregar() {
        String nombre    = JOptionPane.showInputDialog("Nombre del producto:");
        String categoria = JOptionPane.showInputDialog("Categoría (Portatil, Celulares, Perifericos):");
        String precioStr = JOptionPane.showInputDialog("Precio (sin puntos ni comas):");
        String stockStr  = JOptionPane.showInputDialog("Stock disponible:");

        String sql = "INSERT INTO productos(nombre, categoria, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, categoria);
            stmt.setDouble(3, Double.parseDouble(precioStr));
            stmt.setInt(4, Integer.parseInt(stockStr));
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Producto agregado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void verTodos() {
        String sql = "SELECT * FROM productos";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            StringBuilder lista = new StringBuilder("Inventario de Productos\n");

            while (rs.next()) {
                lista.append("ID: ").append(rs.getInt("id"))
                     .append(" | Nombre: ").append(rs.getString("nombre"))
                     .append(" | Categoría: ").append(rs.getString("categoria"))
                     .append(" | Precio: $").append(String.format("%,.0f", rs.getDouble("precio")))
                     .append(" | Stock: ").append(rs.getInt("stock"))
                     .append("\n");
            }
            JOptionPane.showMessageDialog(null, lista.toString());

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void actualizar() {
        String id = JOptionPane.showInputDialog("Ingrese el ID del producto a actualizar:");
        String sqlVerificar = "SELECT * FROM productos WHERE id=?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement stmtVerificar = conn.prepareStatement(sqlVerificar)) {

            stmtVerificar.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmtVerificar.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "No existe ningun producto con ese ID.");
                return;
            }

            String nombre    = JOptionPane.showInputDialog("Nuevo nombre:");
            String categoria = JOptionPane.showInputDialog("Nueva categoría:");
            String precioStr = JOptionPane.showInputDialog("Nuevo precio:");
            String stockStr  = JOptionPane.showInputDialog("Nuevo stock:");

            String sqlUpdate = "UPDATE productos SET nombre=?, categoria=?, precio=?, stock=? WHERE id=?";

            try (PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)) {
                stmtUpdate.setString(1, nombre);
                stmtUpdate.setString(2, categoria);
                stmtUpdate.setDouble(3, Double.parseDouble(precioStr));
                stmtUpdate.setInt(4, Integer.parseInt(stockStr));
                stmtUpdate.setInt(5, Integer.parseInt(id));
                stmtUpdate.executeUpdate();
                JOptionPane.showMessageDialog(null, "Producto actualizado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void eliminar() {
        String id = JOptionPane.showInputDialog("Ingrese el ID del producto a eliminar:");
        String sqlVerificar = "SELECT * FROM productos WHERE id=?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement stmtVerificar = conn.prepareStatement(sqlVerificar)) {

            stmtVerificar.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmtVerificar.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "No existe ningun producto con ese ID.");
                return;
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(null,
                "¿Estas segur@ que desea eliminar el producto con ID " + id + "?");

        if (confirmacion == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM productos WHERE id=?";

            try (Connection conn = ConexionDB.getConexion();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, Integer.parseInt(id));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Producto eliminado correctamente.");

            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
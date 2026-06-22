package Guia2.Inventario.Modelo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import ConexionDB.ConexionDB;

public class InsertarData {

    public void insertarDatosIniciales() {
        String sqlUsuarios = "INSERT OR IGNORE INTO usuarios(username, password, rol) " +
                "VALUES ('admin','admin123','admin'), ('empleado','emp456','empleado')";

        String sqlProductos = "INSERT OR IGNORE INTO productos(nombre, categoria, precio, stock) " +
                "VALUES " +
                "('iPhone 15','Celulares',3999900.00,10)," +
                "('MacBook Air M2','Portatiles',6500000.00,5)," +
                "('Mouse Logitech MX Master','Perifericos',320000.00,25)";

        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlProductos);
            System.out.println("Datos iniciales de Inventario insertados.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
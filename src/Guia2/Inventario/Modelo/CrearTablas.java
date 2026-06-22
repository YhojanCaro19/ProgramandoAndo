package Guia2.Inventario.Modelo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import ConexionDB.ConexionDB;

public class CrearTablas {

    public void crearTablas() {
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id       INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT    NOT NULL UNIQUE," +
                "password TEXT    NOT NULL," +
                "rol      TEXT    NOT NULL DEFAULT 'empleado')";

        String sqlProductos = "CREATE TABLE IF NOT EXISTS productos (" +
                "id        INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre    TEXT    NOT NULL UNIQUE," +
                "categoria TEXT    NOT NULL," +
                "precio    REAL    NOT NULL," +
                "stock     INTEGER NOT NULL)";

        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlProductos);
            System.out.println("Tablas de Inventario creadas correctamente.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
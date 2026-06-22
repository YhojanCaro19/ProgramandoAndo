package Guia2.Restaurante.Modelo;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import ConexionDB.ConexionDB;

public class CrearTablas {

    public void crearTablaUsers() {
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id       INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT    NOT NULL UNIQUE," +
                "password TEXT    NOT NULL," +
                "rol      TEXT    NOT NULL DEFAULT 'empleado')";

        String sqlMenu = "CREATE TABLE IF NOT EXISTS Menu (" +
                "id    INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name  TEXT    NOT NULL," +
                "price REAL    NOT NULL)";

        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlMenu);
            System.out.println("Tabla Usuarios validada.");
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }
}
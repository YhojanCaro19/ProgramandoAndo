package ConexionDB;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializarDB {
    public static void crearTablas() {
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

        String sqlInsertUsers = "INSERT OR IGNORE INTO usuarios(username, password, rol) " +
                "VALUES ('admin','admin123','admin'), ('empleado','emp456','empleado')";

        try (Connection conn = ConexionDB.getConexion();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlProductos);
            stmt.execute(sqlInsertUsers);
            System.out.println("Tablas y datos iniciales creados correctamente.");
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }
}
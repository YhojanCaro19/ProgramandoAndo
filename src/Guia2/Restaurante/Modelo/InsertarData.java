package Guia2.Restaurante.Modelo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import ConexionDB.ConexionDB;

public class InsertarData {

    public void crearTablaUsers() {
        String sqlSeed = "INSERT OR IGNORE INTO usuarios(username, password, rol) " +
                 "VALUES ('admin','1234','admin'), ('juan','abcd','empleado')";
        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement()) {
                stmt.execute(sqlSeed);
                System.out.println("Data insertada.");
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }
}
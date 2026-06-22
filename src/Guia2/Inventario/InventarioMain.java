package Guia2.Inventario;

import java.sql.Connection;
import java.sql.Statement;

import ConexionDB.ConexionDB;
import Guia2.Inventario.Modelo.CrearTablas;
import Guia2.Inventario.Modelo.InsertarData;
import Guia2.Inventario.Vista.LoginVista;
import Guia2.Inventario.Vista.MenuVista;

public class InventarioMain {

    public void iniciar() {
        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute("ALTER TABLE usuarios ADD COLUMN rol TEXT NOT NULL DEFAULT 'empleado'");
        } catch (Exception e) {
            
        }

        new CrearTablas().crearTablas();
        new InsertarData().insertarDatosIniciales();

        while (true) {
            LoginVista loginVista = new LoginVista();
            boolean autenticado = loginVista.mostrarLogin();

            if (!autenticado) break;

            String rol = loginVista.getRolActivo();
            new MenuVista().mostrarMenu(rol);
        }
    }
}
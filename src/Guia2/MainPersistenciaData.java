package Guia2;

import javax.swing.JOptionPane;

import ConexionDB.InicializarDB;
import Guia2.Inventario.Vista.MenuVista;
import Guia2.Restaurante.Modelo.CrearTablas;
import Guia2.Restaurante.Modelo.InsertarData;
import Guia2.Restaurante.Vista.LoginVista;

public class MainPersistenciaData {
    public void MenuBaseDeDatos() {
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                     "Ingresando A Ejercicios Base\n" +
                     "1. Actividad 3.3 Guia 2 Crear Base de Ejemplo\n" +
                     "2. Actividad 3.4 Creando Sistema Con Login\n"));

        if (opcion == 1) {
            InicializarDB.crearTablas();
        }

        if (opcion == 2) {
            CrearTablas crear = new CrearTablas();
            crear.crearTablaUsers();

            InsertarData insertarData = new InsertarData();
            insertarData.crearTablaUsers();

            LoginVista loginVista = new LoginVista();
            loginVista.mostrarLogin();
        }

        if (opcion == 3) {
            Guia2.Inventario.Modelo.CrearTablas crear = new Guia2.Inventario.Modelo.CrearTablas();
            crear.crearTablas();

            Guia2.Inventario.Modelo.InsertarData insertar = new Guia2.Inventario.Modelo.InsertarData();
            insertar.insertarDatosIniciales();

            Guia2.Inventario.Vista.LoginVista loginVista = new Guia2.Inventario.Vista.LoginVista();
            MenuVista menuVista = new MenuVista();

            boolean sesionActiva = true;

            while (sesionActiva) {
                boolean loginExitoso = loginVista.mostrarLogin();

                if (loginExitoso) {
                    menuVista.mostrarMenu(loginVista.getRolActivo());
                } else {
                    sesionActiva = false;
                }
            }
        }
    }
}
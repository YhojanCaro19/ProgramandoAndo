package Guia2.Inventario.Vista;

import javax.swing.JOptionPane;
import Guia2.Inventario.Controlador.ProductoControlador;

public class MenuVista {

    public void mostrarMenu(String rol) {
        ProductoControlador controlador = new ProductoControlador();
        boolean activo = true;

        while (activo) {
            String menu;

            if ("admin".equals(rol)) {
                menu = "Inventario Tienda Tecnológica [ADMIN]\n" +
                       "1. Agregar producto\n" +
                       "2. Ver todos los productos\n" +
                       "3. Actualizar producto\n" +
                       "4. Eliminar producto\n" +
                       "5. Cerrar sesion\n" +
                         "INGRESE UNA OPCION";  
            } else {
                menu = " Inventario Tienda Tecnológica [EMPLEADO]\n" +
                       "1. Ver todos los productos\n" +
                       "2. Cerrar sesión\n" +
                       "INGRESA UNA OPCION";
            }

            String opcion = JOptionPane.showInputDialog(null, menu);
            if (opcion == null) continue;

            if ("admin".equals(rol)) {
                switch (opcion) {
                    case "1": controlador.agregar();    break;
                    case "2": controlador.verTodos();   break;
                    case "3": controlador.actualizar(); break;
                    case "4": controlador.eliminar();   break;
                    case "5":
                        activo = false;
                        JOptionPane.showMessageDialog(null, "Sesión cerrada.");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida.");
                }
            } else {
                switch (opcion) {
                    case "1": controlador.verTodos(); break;
                    case "2":
                        activo = false;
                        JOptionPane.showMessageDialog(null, "Sesión cerrada.");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida.");
                }
            }
        }
    }
}
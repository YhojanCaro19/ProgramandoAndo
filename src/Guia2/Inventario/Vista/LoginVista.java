package Guia2.Inventario.Vista;

import javax.swing.JOptionPane;
import Guia2.Inventario.Controlador.LoginControlador;

public class LoginVista {

    private String rolActivo;

    public boolean mostrarLogin() {
        LoginControlador controlador = new LoginControlador();
        int intentos = 0;

        while (intentos < 3) {
            String usuario  = JOptionPane.showInputDialog(null, "Usuario:");
            String password = JOptionPane.showInputDialog(null, "Contraseña:");

            String rol = controlador.login(usuario, password);

            if (rol != null) {
                JOptionPane.showMessageDialog(null, "¡Bienvenido " + usuario + "!");
                rolActivo = rol;
                return true;
            } else {
                intentos++;
                int restantes = 3 - intentos;
                if (restantes > 0) {
                    JOptionPane.showMessageDialog(null,
                        "Credenciales incorrectas. Te quedan " + restantes + " intentos.");
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Demasiados intentos fallidos, Volviendo al menu principal.");
        return false;
    }

    public String getRolActivo() {
        return rolActivo;
    }
}
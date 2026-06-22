package Guia1;

/*
    Simule un login: usuario correcto 'admin', contrasena '1234'.
    Si coinciden mostrar 'Bienvenido', si no 'Credenciales incorrectas'. Use equals().
*/

import javax.swing.JOptionPane;

public class Ejercicio9 {
    public void login() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 9 "); 

        String usuario = JOptionPane.showInputDialog(null, "Ingrese el usuario: ");

        String contrasena = JOptionPane.showInputDialog(null, "Ingrese la contrasena: ");

            // equals sirve para comparar strings
        if (usuario.equals("admin") && contrasena.equals("1234")) {
            JOptionPane.showMessageDialog(null, "Bienvenido");
        } else {
            JOptionPane.showMessageDialog(null, "Credenciales incorrectas");
        }

    }
}

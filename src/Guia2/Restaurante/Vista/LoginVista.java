package Guia2.Restaurante.Vista;

import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Guia2.Restaurante.Controlador.LoginControlador;

public class LoginVista {
    public void mostrarLogin() {
        JTextField campoUsuario = new JTextField();
        JPasswordField campoClave = new JPasswordField();

        Object[] campos = {
                "Usuario", campoUsuario,
                "Password", campoClave
        };

        JOptionPane.showConfirmDialog(null, campos, "Iniciar Sesion",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        String Usuario = campoUsuario.getText().trim();
        String password = new String(campoClave.getPassword());

        LoginControlador login = new LoginControlador();

        String tipoUser = login.login(Usuario, password);

        if ("admin".equals(tipoUser)) {
            JOptionPane.showMessageDialog(null, "Bienvenido " + Usuario + " - Rol: Admin");
        } else {
            JOptionPane.showMessageDialog(null, "Bienvenido " + Usuario + " - Rol: Vendedor");
        }
    }
}
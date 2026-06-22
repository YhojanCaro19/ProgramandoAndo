package Guia1;

import javax.swing.JOptionPane;

/*
    Imprimir un cuadrado de 6x6 asteriscos usando ciclos for anidados.
*/

public class Ejercicio27 {
    public void Asteriscos() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 27 ");


        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= 6; j++) {
                JOptionPane.showMessageDialog(null, "* ");
            }
            JOptionPane.showMessageDialog(null, "");
        }

    }
}

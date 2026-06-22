package Guia1;

import javax.swing.JOptionPane;

/*
    Imprimir los numeros del 1 al 50 usando un ciclo for.
*/

public class Ejercicio11 {
    public void contador() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 11 "); 

        for (int i = 1; i <= 50; i++) {
            JOptionPane.showMessageDialog(null, i);
        }
    }
}

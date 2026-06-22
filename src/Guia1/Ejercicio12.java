package Guia1;

import javax.swing.JOptionPane;

/*
    Mostrar los numeros del 50 al 1 usando un ciclo for.
*/

public class Ejercicio12 {

    public void mostrarNumeros() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 12 "); 

        for (int i = 50; i >= 1; i--) {
            JOptionPane.showMessageDialog(null, i);
        }
    }
}

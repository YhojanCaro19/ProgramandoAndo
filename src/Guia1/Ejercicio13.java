package Guia1;

import javax.swing.JOptionPane;

/*
    Imprimir todos los numeros pares del 1 al 100 usando un ciclo for
*/

public class Ejercicio13 {

    public void mostrarNumerosPares() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 13 ");

        for (int i = 2; i <= 100; i += 2) {
            JOptionPane.showMessageDialog(null, i);
        }
    }
}

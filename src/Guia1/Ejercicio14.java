package Guia1;

import javax.swing.JOptionPane;

/*
    Imprimir todos los numeros impares del 1 al 100 usando un ciclo while.
*/

public class Ejercicio14 {
    public void mostrarNumerosImpares() {


        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 14 ");

        int i = 1;

        while (i <= 100) {
            JOptionPane.showMessageDialog(null, i);
            i += 2;
        }
    }
}

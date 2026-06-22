package Guia1;

import javax.swing.JOptionPane;

/* 
    Declarar un arreglo de 10 numeros e imprimir cada elemento usando un ciclo for.
*/

public class Ejercicio22 {
    public void arreglo() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 22 ");

        int[] numeros = {5, 12, 37, 8, 64, 21, 99, 3, 47, 16};

        for (int i = 0; i < numeros.length; i++) {
            JOptionPane.showMessageDialog(null, "Posicion [" + i + "]: " + numeros[i]);
        }
    }
}

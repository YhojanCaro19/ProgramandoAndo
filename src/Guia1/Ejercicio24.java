package Guia1;

import javax.swing.JOptionPane;

/*
    Encontrar el numero mayor dentro de un arreglo usando un ciclo for.
*/

public class Ejercicio24 {
    public void NumeroMayor() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 24 ");


        int[] numeros = {5, 12, 37, 8, 64, 21, 99, 3, 47, 16};
        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        JOptionPane.showMessageDialog(null, "El numero mayor es: " + mayor);

    }
}

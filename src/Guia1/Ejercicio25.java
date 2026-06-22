package Guia1;

import javax.swing.JOptionPane;

/*
    Encontrar el numero menor dentro de un arreglo usando un ciclo for.
*/

public class Ejercicio25 {
    public void NumeroMenor() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 25 ");


        int[] numeros = {5, 12, 37, 8, 64, 21, 99, 3, 47, 16};
        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        JOptionPane.showMessageDialog(null, "El numero menor es: " + menor);

    }
}

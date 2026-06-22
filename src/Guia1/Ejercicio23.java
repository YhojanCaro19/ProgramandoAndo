package Guia1;

import javax.swing.JOptionPane;

/*
    Calcular la suma de todos los elementos de un arreglo usando un ciclo for.
*/

public class Ejercicio23 {
    public void sumaarreglo() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 23 ");


        int[] numeros = { 5, 12, 37, 8, 64, 21, 99, 3, 47, 16 };
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        JOptionPane.showMessageDialog(null, "La suma de todos los elementos es: " + suma);
    }
}

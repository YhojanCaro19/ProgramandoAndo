package Guia1;

import javax.swing.JOptionPane;

/*
    Calcular la suma de los numeros impares del 1 al 50 usando un ciclo for.
*/


public class Ejercicio16 {
    public void calcularSumaI() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 16 ");

        int suma = 0;

        for (int i = 1; i <= 50; i += 2) {
            suma += i;
        }

        JOptionPane.showMessageDialog(null, "La suma de los impares del 1 al 50 es: " + suma);
    }
}

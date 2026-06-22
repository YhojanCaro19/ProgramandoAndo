package Guia1;

import javax.swing.JOptionPane;

/*
    Calcular la suma de los numeros del 1 al 100 usando un ciclo for.
*/

public class Ejercicio15 {
    public void calcularSuma() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 15 ");

        int suma = 0;

        for (int i = 1; i <= 100; i++) {
            suma += i;
        }

        JOptionPane.showMessageDialog(null, "La suma del 1 al 100 es: " + suma);
    }
}

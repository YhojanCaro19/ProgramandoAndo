package Guia1;

import javax.swing.JOptionPane;

/*
    Contar cuantos numeros del 1 al 200 son multiples de 10 usando un ciclo for.
*/

public class Ejercicio19 {
    public void multiplos() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 19 ");

        int contador = 0;

        for (int i = 1; i <= 200; i++) {
            if (i % 10 == 0) {
                contador++;
            }
        }

        JOptionPane.showMessageDialog(null, "Cantidad de multiplos de 10 entre 1 y 200: " + contador);
    }
}

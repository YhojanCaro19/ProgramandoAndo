package Guia1;

import javax.swing.JOptionPane;

/*
    Calcular el factorial de un numero almacenado en una variable usando un ciclo for.
*/

public class Ejercicio21 {
    
    public void factorial() {
    
        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 21 ");

        int numero = 5;
        long factorial = 1;

        for (int i = 1; i <= numero; i++) {
            factorial *= i;
        }

        JOptionPane.showMessageDialog(null, "El factorial de " + numero + " es: " + factorial);
    }
        
}

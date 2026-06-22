package Guia1;

import javax.swing.JOptionPane;

/* 
    Mostrar las tablas de multiplicar del 1 al 10 usando ciclos for anidados.
*/

public class Ejercicio18 {

    public void tablas() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 18 ");


        for (int i = 1; i <= 10; i++) {
            JOptionPane.showMessageDialog(null, "--- Tabla del " + i + " ---");

            for (int j = 1; j <= 10; j++) {
                JOptionPane.showMessageDialog(null, i + " x " + j + " = " + (i * j));
                
            }
            JOptionPane.showMessageDialog(null, "");

        }
    }
}

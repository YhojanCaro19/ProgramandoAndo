package Guia1;

import javax.swing.JOptionPane;

/*
    Mostrar la tabla de multiplicar del numero 7 usando un ciclo for.
*/

public class Ejercicio17 {

    public void tabla7() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 17 ");

        for (int i = 1; i <= 10; i++) {
            JOptionPane.showMessageDialog(null, "7 x " + i + " = " + (7 * i));
        }
    }
        
}

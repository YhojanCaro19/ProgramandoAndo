package Guia1;

import javax.swing.JOptionPane;

/*
    Mostrar los numeros del 1 al 100 que sean divisibles entre 3 Y entre 5 simultaneamente.
*/

public class Ejercicio20 {
    public void simultaneo() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 20 ");

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                JOptionPane.showMessageDialog(null, i);
            }
        }
    }
}

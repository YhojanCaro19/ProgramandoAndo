package Guia1;

import javax.swing.JOptionPane;

/*
    Mostrar los primeros 20 numeros y su cubo (n^3) usando un ciclo for.
*/

public class Ejercicio28 {
    public void NumerosYCubo() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 28 ");


        for (int i = 1; i <= 20; i++) {
            long cubo = (long) i * i * i;
            JOptionPane.showMessageDialog(null, i + "^3 = " + cubo);
        }

    }
}

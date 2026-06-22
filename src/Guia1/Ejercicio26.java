package Guia1;

import javax.swing.JOptionPane;

/*
    Contar cuantas veces aparece un numero especifico dentro de un arreglo
*/

public class Ejercicio26 {
    public void Veces() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 26 ");


        int[] numeros = {5, 12, 37, 5, 64, 21, 5, 3, 47, 5};
        int buscar = 5;
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                contador++;
            }
        }

        JOptionPane.showMessageDialog(null, "El numero " + buscar + " aparece " + contador + " veces");

    }
}

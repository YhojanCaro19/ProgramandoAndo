package Guia1;

import javax.swing.JOptionPane;

/*
    Recorrer una cadena de texto e imprimir cada caracter en una linea usando un ciclo for.
*/

public class Ejercicio29 {
    public void RecorrerCadena() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 29 ");


        String texto = "Hola Mundo";

        for (int i = 0; i < texto.length(); i++) {
            JOptionPane.showMessageDialog(null, texto.charAt(i));
        }

    }
}

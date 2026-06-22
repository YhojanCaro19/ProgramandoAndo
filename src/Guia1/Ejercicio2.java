package Guia1;

import javax.swing.JOptionPane;

/*
    Solicite un numero entero y determine si es Par o Impar.
    Use el operador modulo (%).
*/

public class Ejercicio2 {
    public void Operador() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 2 ");

        int Numero = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Ingrese su numero:"));

        if(Numero % 2 == 0){

            JOptionPane.showMessageDialog(null, "Su numero es par ");

        } else if (Numero % 2 != 0){

            JOptionPane.showMessageDialog(null, "Su numero es impar ");

        } else if (Numero == 0) {

            JOptionPane.showMessageDialog(null, "El numero es 0 ");

        } else {

            JOptionPane.showMessageDialog(null, "El numero es invalido ");

        }

    }
}

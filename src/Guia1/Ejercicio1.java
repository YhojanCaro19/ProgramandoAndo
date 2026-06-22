package Guia1;

import javax.swing.JOptionPane;

/*
    Pida un numero entero al usuario e imprima si es Positivo,
    Negativo o Cero. Use if - else if - else.
*/

public class Ejercicio1 {
    public void Numero() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 1");

        int Numero = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Ingrese su numero:"));

        if(Numero < 0){

            JOptionPane.showMessageDialog(null, "Su numero es negativo ");

        } else if (Numero > 0){

            JOptionPane.showMessageDialog(null, "Su numero es positivo ");

        } else if (Numero == 0) {

            JOptionPane.showMessageDialog(null, "El numero es 0 ");

        } else {

            JOptionPane.showMessageDialog(null, "El numero es invalido ");

        }

    }
}

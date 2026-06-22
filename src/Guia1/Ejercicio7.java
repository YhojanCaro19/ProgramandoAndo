package Guia1;

import javax.swing.JOptionPane;

/*
    Solicite tres numeros e imprima cual es el mayor. Extra: si hay empate entre dos o los tres, indicarlo. 
*/

public class Ejercicio7 {
    public  void EncontrarMayor() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 7 ");

        Double Numero1 = Double.parseDouble(JOptionPane.showInputDialog(null, 
            "Ingrese su nota: "));

        Double Numero2 = Double.parseDouble(JOptionPane.showInputDialog(null, 
            "Ingrese su nota: "));

        Double Numero3 = Double.parseDouble(JOptionPane.showInputDialog(null, 
            "Ingrese su nota: "));

        if (Numero1 == Numero2 && Numero1 == Numero3) {
            JOptionPane.showMessageDialog(null, "Los tres numeros estan empatados en: " + Numero1);

        } else if (Numero1 == Numero2 && Numero3 > Numero1) {
            JOptionPane.showMessageDialog(null, "Empate entre 1 y 2. El mayor es el 3 con: " + Numero3);

        } else if (Numero1 == Numero3 && Numero2 > Numero1) {
            JOptionPane.showMessageDialog(null, "Empate entre 1 y 3. El mayor es el 2 con: " + Numero2);

        } else if (Numero2 == Numero3 && Numero1 > Numero2) {
            JOptionPane.showMessageDialog(null, "Empate entre 2 y 3. El mayor es el 1 con: " + Numero1);

        } else if (Numero1 == Numero2 && Numero1 > Numero3) {
            JOptionPane.showMessageDialog(null, "Empate entre 1 y 2, ambos son los mayores con: " + Numero1);

        } else if (Numero1 == Numero3 && Numero1 > Numero2) {
            JOptionPane.showMessageDialog(null, "Empate entre 1 y 3, ambos son los mayores con: " + Numero1);

        } else if (Numero2 == Numero3 && Numero2 > Numero1) {
            JOptionPane.showMessageDialog(null, "Empate entre 2 y 3, ambos son los mayores con: " + Numero2);

        } else if (Numero1 > Numero2 && Numero1 > Numero3) {
            JOptionPane.showMessageDialog(null, "El mayor es el 1 con: " + Numero1);

        } else if (Numero2 > Numero1 && Numero2 > Numero3) {
            JOptionPane.showMessageDialog(null, "El mayor es el 2 con: " + Numero2);

        } else {
            JOptionPane.showMessageDialog(null, "El mayor es el 3 con: " + Numero3);
        }

    }
}

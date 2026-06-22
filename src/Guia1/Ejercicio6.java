package Guia1;

import javax.swing.JOptionPane;

/* 
    Pida una nota entre 0 y 100 y clasifiquela: 90-100 Excelente, 80-89 Bueno,
    70-79 Aceptable, 60-69 Insuficiente, <60 Reprobado. Valide el rango
*/

public class Ejercicio6 {
    public void ClasificarNota() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 6 ");

        int Nota = Integer.parseInt(JOptionPane.showInputDialog(null, 
            "Ingrese su nota: "));


        if(Nota >= 0  && Nota <= 100){

            if (Nota >= 90 && Nota <= 100){

                JOptionPane.showMessageDialog(null, "Excelente ");

            } else if (Nota >= 80 && Nota <= 90) {

                JOptionPane.showMessageDialog(null, "Bueno ");

            } else if (Nota >= 70 && Nota <= 79) {

                JOptionPane.showMessageDialog(null, "Aceptable ");

            } else if (Nota >= 60 && Nota <= 69) {

                JOptionPane.showMessageDialog(null, "Insuficiente ");

            } else {

                JOptionPane.showMessageDialog(null, "Reprobado ");

            }

        } else {

            JOptionPane.showMessageDialog(null, "Nota no valida ");

        }
    }
}

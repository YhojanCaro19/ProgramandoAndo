package Guia1;

import javax.swing.JOptionPane;

/*
    Pida la edad del usuario. Si es >= 18 mostrar 'Puede ingresar',
    si es menor 'Acceso denegado', si es negativa 'Edad invalida'.
*/

public class Ejercicio3 {

   public void Edad() {

      JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 3");

        int Edad = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Ingrese su edad:"));


        if(Edad >= 18 ){

            JOptionPane.showMessageDialog(null, "Puede ingresar ");

        } else if (Edad < 18 && Edad > 0){

            JOptionPane.showMessageDialog(null, "Acceso denegado ");

        } else {

            JOptionPane.showMessageDialog(null, "Edad no valida ");

        }

   }
}

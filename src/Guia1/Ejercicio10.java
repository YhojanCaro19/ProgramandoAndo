package Guia1;

import javax.swing.JOptionPane;

/*
    Solicite peso (kg) y altura (m). Calcule IMC = peso / (altura * altura).
    Clasifique: <18.5 Bajo peso, 18.5-24.9 Normal, 25-29.9 Sobrepeso, >=30 Obesidad.
*/

public class Ejercicio10 {
    public void peso() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 10 ");

        double peso = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese su peso en Kg: "));
        double altura = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese su Altura en M: "));

        double IMC = peso / (altura * altura);

        if (IMC < 18.5) {
            JOptionPane.showMessageDialog(null, "Bajo peso");
        } else if (IMC >= 18.5 && IMC <= 24.9) {
            JOptionPane.showMessageDialog(null, "Normal");
        } else if (IMC >= 25 && IMC <= 29.9) {
            JOptionPane.showMessageDialog(null, "Sobrepeso");
        } else if (IMC >= 30) {
            JOptionPane.showMessageDialog(null, "Obesidad");
        }
    }
}

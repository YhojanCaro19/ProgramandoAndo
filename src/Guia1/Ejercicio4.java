package Guia1;

/*
    Solicite dos numeros y un operador (+, -, *, /). 
    Realice la operacion con switch. Valide la division entre cero.
*/

import javax.swing.JOptionPane;

public class Ejercicio4 {
    public void Operaciones() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 4 ");

        double Numero1 = Double.parseDouble(JOptionPane.showInputDialog(null, 
            "Ingrese su numero: "));


        double Numero2 = Double.parseDouble(JOptionPane.showInputDialog(null, 
            "Ingrese su segundo numero: "));


        JOptionPane.showMessageDialog(null, "Elija la operacion:"); 

        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
            "--- Elija la operacion: ---\n" +
                "1. Suma\n" +
                "2. Resta\n" +
                "3. Multiplicacion\n" +
                "4. Division\n"));


        switch (opcion) {
            case 1:
                JOptionPane.showMessageDialog(null, "Resultado: " + (Numero1 + Numero2));
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Resultado: " + (Numero1 - Numero2));
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Resultado: " + (Numero1 * Numero2));
                break;
            case 4:
                if(Numero2 != 0 ){

                    JOptionPane.showMessageDialog(null, "Resultado: " + (Numero1 / Numero2));
                    break;

                } else {

                    JOptionPane.showMessageDialog(null, "No se puede dividir entre 0 ");
                    break;
                }
                  
            default:
                JOptionPane.showMessageDialog(null, "La opcion no es valida");
                break;
        }

    }
}

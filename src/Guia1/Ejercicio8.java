package Guia1;

/*
    Solicite el valor de una compra y aplique descuento: >$500.000 = 20%,
    >$200.000 = 15%, >$100.000 = 10%. Mostrar valor original, descuento y total.
*/

import javax.swing.JOptionPane;

public class Ejercicio8 {
    public void AplicarDescuento() {

        JOptionPane.showMessageDialog(null, "Ingresando al ejercicio 8 ");

        double porcentaje = 0;

        double valorCompra = Double.parseDouble(JOptionPane.showInputDialog(null, 
            "Ingrese el valor de la compra: "));

        if (valorCompra > 500000) {
            porcentaje = 20;
        } else if (valorCompra > 200000) {
            porcentaje = 15;
        } else if (valorCompra > 100000) {
            porcentaje = 10;
        }

        double descuento = valorCompra * (porcentaje / 100);
        double total = valorCompra - descuento;

        JOptionPane.showMessageDialog(null, "Valor original: $" + valorCompra);

        if (porcentaje == 0) {
            JOptionPane.showMessageDialog(null, 
                "No aplica descuento");
        } else {
            JOptionPane.showMessageDialog(null, "Descuento (" + (int)porcentaje + "%): -$" + descuento);
        }

        JOptionPane.showMessageDialog(null, "Total a pagar:  $" + total);
    }
}

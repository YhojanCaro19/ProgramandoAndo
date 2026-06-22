package Guia1;

import javax.swing.JOptionPane;

public class GuiaMain {

    public void Guia1() {

        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Bienvenido a lista de ejercicios Guia 1 \n" +
                        "1. Ejercicios Estructuras Condicionales\n" +
                        "2. Ejercicios practicos [ciclos for, while y arreglos]\n" +
                                       "INGRESE UNA OPCION\n"));

        if (opcion == 1) {
            int subOpcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "    ESTRUCTURAS CONDICIONALES    \n" +
                            "1.  Clasificar numero (positivo, negativo o cero)\n" +
                            "2.  Determinar si un numero es par o impar\n" +
                            "3.  Clasificar edad (nino, joven, adulto, anciano)\n" +
                            "4.  Calculadora basica (+, -, *, /)\n" +
                            "5.  Determinar si un anio es bisiesto\n" +
                            "6.  Clasificar nota (A, B, C, D, F)\n" +
                            "7.  Encontrar el mayor de tres numeros\n" +
                            "8.  Aplicar descuento segun valor de compra\n" +
                            "9.  Sistema de login (usuario y contraseña)\n" +
                            "10. Calcular IMC y clasificar\n" +
                                     "INGRESE UNA OPCION\n"));

            if (subOpcion == 1) {
                Ejercicio1();
            } else if (subOpcion == 2) {
                Ejercicio2();
            } else if (subOpcion == 3) {
                Ejercicio3();
            } else if (subOpcion == 4) {
                Ejercicio4();
            } else if (subOpcion == 5) {
                Ejercicio5();
            } else if (subOpcion == 6) {
                Ejercicio6();
            } else if (subOpcion == 7) {
                Ejercicio7();
            } else if (subOpcion == 8) {
                Ejercicio8();
            } else if (subOpcion == 9) {
                Ejercicio9();
            } else if (subOpcion == 10) {
                Ejercicio10();
            } else {
                JOptionPane.showMessageDialog(null, "Opcion invalida");
            }

        } else if (opcion == 2) {
            int subOpcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "    CICLOS FOR, WHILE Y ARREGLOS    \n" +
                            "11. Contador del 1 al 100 con while\n" +
                            "12. Mostrar numeros del 1 al 50 con for\n" +
                            "13. Mostrar numeros pares del 1 al 50\n" +
                            "14. Mostrar numeros impares del 1 al 50\n" +
                            "15. Calcular suma del 1 al N con for\n" +
                            "16. Calcular suma del 1 al N con while\n" +
                            "17. Tabla de multiplicar del numero 7\n" +
                            "18. Tablas de multiplicar del 1 al 10\n" +
                            "19. Multiplos de un numero hasta 100\n" +
                            "20. Contadores simultaneos ascendente y descendente\n" +
                            "21. Calcular el factorial de un numero\n" +
                            "22. Llenar e imprimir un arreglo de 5 elementos\n" +
                            "23. Calcular la suma de elementos de un arreglo\n" +
                            "24. Encontrar el numero mayor de un arreglo\n" +
                            "25. Encontrar el numero menor de un arreglo\n" +
                            "26. Contar cuantas veces aparece un numero en un arreglo\n" +
                            "27. Imprimir un cuadrado de 6x6 asteriscos\n" +
                            "28. Imprimir numeros del 1 al 10 y su cubo\n" +
                            "29. Recorrer una cadena e imprimir cada caracter\n" +
                                           "INGRESE UNA OPCION\n"));

            if (subOpcion == 11) {
                Ejercicio11();
            } else if (subOpcion == 12) {
                Ejercicio12();
            } else if (subOpcion == 13) {
                Ejercicio13();
            } else if (subOpcion == 14) {
                Ejercicio14();
            } else if (subOpcion == 15) {
                Ejercicio15();
            } else if (subOpcion == 16) {
                Ejercicio16();
            } else if (subOpcion == 17) {
                Ejercicio17();
            } else if (subOpcion == 18) {
                Ejercicio18();
            } else if (subOpcion == 19) {
                Ejercicio19();
            } else if (subOpcion == 20) {
                Ejercicio20();
            } else if (subOpcion == 21) {
                Ejercicio21();
            } else if (subOpcion == 22) {
                Ejercicio22();
            } else if (subOpcion == 23) {
                Ejercicio23();
            } else if (subOpcion == 24) {
                Ejercicio24();
            } else if (subOpcion == 25) {
                Ejercicio25();
            } else if (subOpcion == 26) {
                Ejercicio26();
            } else if (subOpcion == 27) {
                Ejercicio27();
            } else if (subOpcion == 28) {
                Ejercicio28();
            } else if (subOpcion == 29) {
                Ejercicio29();
            } else {
                JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Opcion invalida");
        }
    }

    public void Ejercicio1() {
        Ejercicio1 IMC = new Ejercicio1();
        IMC.Numero();
    }

    public void Ejercicio2() {
        Ejercicio2 IMC = new Ejercicio2();
        IMC.Operador();
    }

    public void Ejercicio3() {
        Ejercicio3 IMC = new Ejercicio3();
        IMC.Edad();
    }

    public void Ejercicio4() {
        Ejercicio4 IMC = new Ejercicio4();
        IMC.Operaciones();
    }

    public void Ejercicio5() {
        Ejercicio5 IMC = new Ejercicio5();
        IMC.Bisiesto();
    }

    public void Ejercicio6() {
        Ejercicio6 IMC = new Ejercicio6();
        IMC.ClasificarNota();
    }

    public void Ejercicio7() {
        Ejercicio7 IMC = new Ejercicio7();
        IMC.EncontrarMayor();
    }

    public void Ejercicio8() {
        Ejercicio8 IMC = new Ejercicio8();
        IMC.AplicarDescuento();
    }

    public void Ejercicio9() {
        Ejercicio9 IMC = new Ejercicio9();
        IMC.login();
    }

    public void Ejercicio10() {
        Ejercicio10 IMC = new Ejercicio10();
        IMC.peso();
    }

    public void Ejercicio11() {
        Ejercicio11 IMC = new Ejercicio11();
        IMC.contador();
    }

    public void Ejercicio12() {
        Ejercicio12 IMC = new Ejercicio12();
        IMC.mostrarNumeros();
    }

    public void Ejercicio13() {
        Ejercicio13 IMC = new Ejercicio13();
        IMC.mostrarNumerosPares();
    }

    public void Ejercicio14() {
        Ejercicio14 IMC = new Ejercicio14();
        IMC.mostrarNumerosImpares();
    }

    public void Ejercicio15() {
        Ejercicio15 IMC = new Ejercicio15();
        IMC.calcularSuma();
    }

    public void Ejercicio16() {
        Ejercicio16 IMC = new Ejercicio16();
        IMC.calcularSumaI();
    }

    public void Ejercicio17() {
        Ejercicio17 IMC = new Ejercicio17();
        IMC.tabla7();
    }

    public void Ejercicio18() {
        Ejercicio18 IMC = new Ejercicio18();
        IMC.tablas();
    }

    public void Ejercicio19() {
        Ejercicio19 IMC = new Ejercicio19();
        IMC.multiplos();
    }

    public void Ejercicio20() {
        Ejercicio20 IMC = new Ejercicio20();
        IMC.simultaneo();
    }

    public void Ejercicio21() {
        Ejercicio21 IMC = new Ejercicio21();
        IMC.factorial();
    }

    public void Ejercicio22() {
        Ejercicio22 IMC = new Ejercicio22();
        IMC.arreglo();
    }

    public void Ejercicio23() {
        Ejercicio23 IMC = new Ejercicio23();
        IMC.sumaarreglo();
    }

    public void Ejercicio24() {
        Ejercicio24 IMC = new Ejercicio24();
        IMC.NumeroMayor();
    }

    public void Ejercicio25() {
        Ejercicio25 IMC = new Ejercicio25();
        IMC.NumeroMenor();
    }

    public void Ejercicio26() {
        Ejercicio26 IMC = new Ejercicio26();
        IMC.Veces();
    }

    public void Ejercicio27() {
        Ejercicio27 IMC = new Ejercicio27();
        IMC.Asteriscos();
    }

    public void Ejercicio28() {
        Ejercicio28 IMC = new Ejercicio28();
        IMC.NumerosYCubo();
    }

    public void Ejercicio29() {
        Ejercicio29 IMC = new Ejercicio29();
        IMC.RecorrerCadena();
    }

}
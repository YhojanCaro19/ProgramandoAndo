package Guia2;
import javax.swing.JOptionPane;

public class Guia2Main {
    public void Guia2(){

        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Bienvenido a lista de ejercicios Guia 2 \n" +
                        "1. Ejercicios Try catch\n" +
                        "2. Ejercicios con Base de Datos\n" +
                        "3. Inventario Tienda Tecnologica\n" +
                        "INGRESA UNA OPCION\n"));

        if (opcion == 1) {
            int subOpcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "  TRY CATCH  \n" +
                            "1.  Division entera basica\n" +
                            "2.  Conversión de temperatura\n" +
                            "3.  Calculadora de IMC\n" +
                            "4.  Acceso a arreglo por indice\n" +
                            "5.  Validación con bucle\n" +
                            "6.  Cancelación del dialogo\n" +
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
            } else {
                JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        }

        if (opcion == 2) {
            MainPersistenciaData menuBaseDeDatos = new MainPersistenciaData();
            menuBaseDeDatos.MenuBaseDeDatos();
        }

        if (opcion == 3) {
        Guia2.Inventario.InventarioMain inventario = new Guia2.Inventario.InventarioMain();    
            inventario.iniciar();
        }
    }

    public void Ejercicio1(){
        Ejercicio1 IMC = new Ejercicio1();
        IMC.DivisiónEnteraBasica();
    }
    public void Ejercicio2(){
        Ejercicio2 IMC = new Ejercicio2();
        IMC.ConversiónDeTemperatura();
    }
    public void Ejercicio3(){
        Ejercicio3 IMC = new Ejercicio3();
        IMC.CalculadoraDeIMC();
    }
    public void Ejercicio4(){
        Ejercicio4 IMC = new Ejercicio4();
        IMC.AccesoAArregloPorÍndice();
    }
    public void Ejercicio5(){
        Ejercicio5 IMC = new Ejercicio5();
        IMC.ValidaciónConBucleRetry();
    }
    public void Ejercicio6(){
        Ejercicio6 IMC = new Ejercicio6();
        IMC.CancelaciónDelDiálogo();
    }
}
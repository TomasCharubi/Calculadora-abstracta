package e9_cap2_java_vip;

import java.util.Scanner;

public class Exterior {

    //Declaramos una variable tipo Scanner.
    Scanner ingreso = new Scanner(System.in);
    //Declaramos los atributos.
    private int num_1;
    private int num_2;
    private int resultado;
    private int bandera = 0;

    //Construimos el primer metodo.
    private int ingresoNum_1() {
        System.out.print("INGRESE EL PRIMER DIGITO:");
        /*Aqui puede ocurrir que el usuario ingrese un dato
        que no sea un int, entonces tratamos mediante excepciones.
         */
        try {
            num_1 = ingreso.nextInt();
            ingreso.nextLine();
        } catch (Exception e) {
            //Llegamos a este bloque si ocurrio ese error esperado.
            System.out.println("Ocurrio un error inesperado.");
            //Activamos la bandera.
            bandera = 1;
        }
        //Utilizaremos la bandera para ver si seguir o no ejecutando
        return bandera;
    }

    //Construimos el segundo metodo.
    private int ingresoNum_2() {
        System.out.print("INGRESE EL SEGUNDO DIGITO:");
        /*Aqui puede ocurrir que el usuario ingrese un dato
        que no sea un int, entonces tratamos mediante excepciones.
         */
        try {
            num_2 = ingreso.nextInt();
            ingreso.nextLine();
        } catch (Exception e) {
            //Llegamos a este bloque si ocurrio ese error esperado.
            System.out.println("Ocurrio un error inesperado.");
            bandera = 1;
        }
        return bandera;
    }

    //Construimos el tercer metodo.
    public void dividir() {
        //Llamamos a los anteriores metodos y verificamos la bandera.
        if (ingresoNum_1() == 0 && ingresoNum_2() == 0) {
            /*Al momento de dividir, hay que estar atentos a que 
            el segundo digito no sea cero, trataremos con excepciones.
             */
            try {
                resultado = num_1 / num_2;
                System.out.println("EL RESULTADO ES:" + resultado);
            } catch (Exception e) {
                System.out.println("No se puede dividir por cero.");
            }
        }
    }
}

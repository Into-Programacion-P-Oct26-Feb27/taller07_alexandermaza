/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problema01;
import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Problema01 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        boolean ciclo = true;
        int contador = 0;
        int sumaEdades = 0;
        double sumaEstaturas = 0;
        String nombre;
        String posicion;
        int edad;
        double estatura;
        String continuar;
        String listaJugadores = "Listado de Jugadores\n";
        String listaEdades = "Listado de Edades\n";

        while (ciclo == true) {
            System.out.println("Ingrese el nombre del jugador");
            nombre = entrada.nextLine();

            System.out.println("Ingrese la posición en el campo de juego");
            posicion = entrada.nextLine();

            System.out.println("Ingrese la edad");
            edad = entrada.nextInt();

            System.out.println("Ingrese la estatura");
            estatura = entrada.nextDouble();
            entrada.nextLine(); 

            contador = contador + 1;
            sumaEdades = sumaEdades + edad;
            sumaEstaturas = sumaEstaturas + estatura;

            listaJugadores = String.format("%s%d. %s -%s-, edad %d,"
                    + " estatura %.2f\n",
                    listaJugadores, contador, nombre, posicion, edad, estatura);

            listaEdades = String.format("%s%d\n", listaEdades, edad);

            System.out.println("Desea ingresar otro jugador? Ingrese si o no");
            continuar = entrada.nextLine();
            if (continuar.equals("no")) {
                ciclo = false;
            }
        }

        System.out.printf("%s", listaJugadores);
        System.out.printf("%s", listaEdades);

        if (contador > 0) {
            System.out.printf("Promedio de edades: %.1f\n",
                    (double) sumaEdades / contador);
            System.out.printf("Promedio de estaturas: %.2f\n",
                    sumaEstaturas / contador);
        }
    }
}

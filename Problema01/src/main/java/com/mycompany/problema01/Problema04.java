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
public class Problema04 {
    public static void main(String[] args) {
        int n = 1;
        int denominador;
        int signo = 1;
        double termino;
        double suma = 0;
        String reporte = "";

        while (n <= 8) {
            denominador = 2 * n - 1;
            termino = signo * (1.0 / denominador);
            suma = suma + termino;

            if (signo == 1) {
                if (n == 1) {
                    reporte = reporte + "1";
                } else {
                    reporte = reporte + " + 1/" + denominador;
                }
            } else {
                reporte = reporte + " - 1/" + denominador;
            }

            signo = signo * -1;
            n = n + 1;
        }

        reporte = reporte + "\nResultado = " + suma;
        System.out.println(reporte);
    }
}

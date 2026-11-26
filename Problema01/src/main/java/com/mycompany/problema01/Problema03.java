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
public class Problema03 {
    public static void main(String[] args) {
        int n = 1;
        int resultado;
        String reporte = "";

        while (n <= 6) {
            resultado = n * n + 1;
            reporte = reporte + resultado + "\n";   
            n = n + 1;
        }

        System.out.println(reporte);
    }
}

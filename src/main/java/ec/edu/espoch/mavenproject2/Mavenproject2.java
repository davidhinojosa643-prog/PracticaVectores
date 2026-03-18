/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.mavenproject2;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class Mavenproject2 {

    public static void main(String[] args) {
//HOLA MUNDO
        Scanner entrada = new Scanner(System.in);
        //solicitar al usuario
        double promedio= 0.0;
        int ValorTotal = 0;
        int ValorMax = 0;
        int VentasSP = 0;
        int[] Ventas = new int[7];
        System.out.println("Ingrese los valore de ventas: ");
        for (int i = 0; i < Ventas.length; i++) {
            Ventas[i] = entrada.nextInt();
            ValorTotal = ValorTotal + Ventas[i];
        }
        for (int i = 0; i < Ventas.length; i++) {
            System.out.println("Venta " + i + ":" + Ventas[i]);

        }
        for (int i = 0; i < Ventas.length; i++) {
            if (Ventas[i] > ValorMax) {
                ValorMax = Ventas[i];
            }
            if (Ventas[i]>promedio){
                VentasSP++;
            }

            System.out.println("Valor total: " + ValorTotal);
            System.out.println("Promedio ventas:" + (ValorTotal / Ventas.length));
            System.out.println("Valor Maximo: " + ValorMax);
            System.out.println("Num. de días : " + VentasSP);

        }
    }
}
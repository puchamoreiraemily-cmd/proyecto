/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Proyecto {

    public static void main(String[] args) {
      Scanner sc = new Scanner (System.in);
      
      //Crear matriz de 5x5
      int[][] matriz = new int[5][5];
      
      //Ingreso de datos
      for (int fila = 0; fila < 5; fila++) {
          for(int columna =0; columna <5; columna++) {
              System.out.print("Ingrese el valor para la posición [" + fila + "][" + columna + "]: ");
              matriz[fila][columna]= sc.nextInt();
           }
      }
      
      //Mostrar matriz en tabla 
      System.out.println("\nMatriz ingresada:");
              
      for(int fila = 0; fila < 5; fila++) {
          for(int columna = 0; columna < 5; columna++) {
              System.out.print(matriz[fila][columna] + "\t");
          }
          System.out.println();  // Salto de línea al terminar cada fila
      }
      sc.close();
   }
}
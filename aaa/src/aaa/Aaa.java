/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aaa;

import java.util.Scanner;

/**
 *
 * @author Bigoduda
 */
public class Aaa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        int n, m;

        // Leitura das dimensões
        System.out.print("Digite o número de linhas (n): ");
        n = sc.nextInt();

        System.out.print("Digite o número de colunas (m): ");
        m = sc.nextInt();

        int[][] matriz = new int[n][m];

        // Leitura da matriz
        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        // Impressão da matriz transposta
        System.out.println("\nMatriz transposta:");
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
} // TODO code application logic here
   
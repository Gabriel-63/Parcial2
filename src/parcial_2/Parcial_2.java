/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial_2;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class Parcial_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        do{
            System.out.println("+++++++++++++ Calculadora de Matrices +++++++++++++++");
            System.out.println("1. (2a) + (3b)");
            System.out.println("2. a - b");
            System.out.println("3. (4a)-(3b)");
            System.out.println("4. salir");
            op = sc.nextInt();
            switch (op) {
                case 1: {
                    System.out.println("(2a) + (3b)");
                    op1();
                    break;
                }
                case 2: {
                    System.out.println("Opción 2: a - b");
                    op2();
                    break;
                }
                case 3: {
                    System.out.println("Opción 3: (4a)-(3b)");
                    op3();
                    break;
                }
                case 4: {
                    System.out.println("Saliendo del programa...");
                    break;
                }
                default: {
                    System.out.println("Ingrese una opcion valida ");
                }
            }
        }while (op != 4);     
    }
    public static void op1() {
        Scanner sc = new Scanner(System.in);
        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;

        System.out.println("Ingrese valores de la Matriz A:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Ingrese valores de la Matriz B:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        System.out.println("Resultado de (2a) + (3b):");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] =  2 * A[i][j] + 3 * B[i][j];
                System.out.print("|" + R[i][j] + "|\t");
            }
            System.out.println();
        } 
    }
    public static void op2() {
        Scanner sc = new Scanner(System.in);
        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;

        System.out.println("Ingrese valores de la Matriz A:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Ingrese valores de la Matriz B:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        System.out.println("Resultado de a - b:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = A[i][j] - B[i][j];
                System.out.print("|" + R[i][j] + "|\t");
            }
            System.out.println();
        } 
    }
    public static void op3() {
        Scanner sc = new Scanner(System.in);
        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] R = new int[2][2];
        int i, j;

        System.out.println("Ingrese valores de la Matriz A:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Ingrese valores de la Matriz B:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        System.out.println("Resultado de 4a - 3b:");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = (4*A[i][j]) - (3*B[i][j]);
                System.out.print("|" + R[i][j] + "|\t");
            }
            System.out.println();
        }
        
    }
}

    


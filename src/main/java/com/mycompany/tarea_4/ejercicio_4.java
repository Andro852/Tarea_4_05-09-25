
package com.mycompany.tarea_4;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class ejercicio_4 {
    public static void main(String[] args) {
        int i, n, p, m;
        String op;
        int[] num=new int[10];
        Scanner lector=new Scanner(System.in);
        System.out.println("Programa que pida 10 numeros");
        
        do{
            
        p=0;
        m=0;
        
        System.out.println("Ingrese 10 numeros:");
        for(i=0;i<10;i++){
            num[i]=lector.nextInt();
        }
        for(i=0;i<10;i++){
            if (num[i] % 2 == 0) {
                    p++;
                } else {
                    m++;
                }
        }
        
            System.out.println("Numeros pares: "+p); 
            System.out.println("Numeros impares: "+m);
            
            
            System.out.println("\nLista de numeros pares:");
            for (i = 0; i < 10; i++) {
                if (num[i] % 2 == 0) {
                    System.out.print(num[i] + " ");
                }
            }

            System.out.println("\nLista de numeros impares:");
            for (i = 0; i < 10; i++) {
                if (num[i] % 2 != 0) {
                    System.out.print(num[i] + " ");
                }
            }
            System.out.println("\n");
            
            System.out.println("Quiere continuar?");
            op=lector.next().toUpperCase();
        }while(op.equals("SI"));    
        }
        
    }
   


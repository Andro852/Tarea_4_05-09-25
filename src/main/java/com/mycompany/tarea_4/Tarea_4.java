
package com.mycompany.tarea_4;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class Tarea_4 {

    public static void main(String[] args) {
        int i;
        int[] num = new int[5];
        Scanner lector=new Scanner(System.in);
        System.out.println("Programa de 5 numero");
        for(i=0;i<5;i++){
            System.out.println("Ingrese numero "+i);
            num[i]=lector.nextInt();
            
        }
        System.out.println("El numero 1 es: "+num[0]);
        System.out.println("El numero 2 es: "+num[1]);
        System.out.println("El numero 3 es: "+num[2]);
        System.out.println("El numero 4 es: "+num[3]);
        System.out.println("El numero 5 es: "+num[4]);
    }
}

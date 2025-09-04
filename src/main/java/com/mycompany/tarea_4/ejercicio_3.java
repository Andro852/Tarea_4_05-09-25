
package com.mycompany.tarea_4;
import java.util.Scanner;

/**
 *
 * @author Jonatan
 */
public class ejercicio_3 {
    public static void main(String[] args) {
        int i, n;
        String op;
        int[] num=new int[6];
        Scanner lector=new Scanner(System.in);
        System.out.println("Leer 6 numeros mostrarlos de forma inversa");
        for(i=0;i<6;i++){
            do {
            System.out.println("Ingrese 6 numeros:");
            for (i=0;i<6;i++){
                num[i]=lector.nextInt();
            }

            System.out.println("Los numeros en orden inverso son:");
            for (i=5;i>=0;i--){
                System.out.println("Posicion"+(i+1)+": "+num[i]);
            }

            System.out.println("Desea ingresar otros 6 numeros?");
            op=lector.next().toUpperCase();

        } while (op.equals("SI"));
    }
}
    
}

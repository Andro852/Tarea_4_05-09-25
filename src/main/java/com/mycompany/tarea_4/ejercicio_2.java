
package com.mycompany.tarea_4;
import java.util.Scanner;


/**
 *
 * @author Jonatan
 */
public class ejercicio_2 {
    public static void main(String[] args) {
        int i, n;
        String op="SI";
        int[] num = new int[9];
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese 8 numero");
        for(i=0;i<8;i++){
            System.out.println("Ingrese el numero: "+i);
            num[i]=lector.nextInt();  
        }
        do{
            System.out.println("Consultar una nota: ");
            n=lector.nextInt();
            System.out.println("La nota en la pocision "+n+" es "+num[n-1]);  
            System.out.println("quiere consultar otra nota? ");
            op=lector.next().toUpperCase();
        }while(op.equals("SI"));
        
    }
    
}

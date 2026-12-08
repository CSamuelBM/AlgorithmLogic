package Seccion_2;

import java.util.Scanner;

public class Numeros_Positivos {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        double numeros[]= new double[6];
        
        for(int i= 0; i< numeros.length; i++)
            numeros[i]= cs.nextDouble();
        
        NumerosPositivos(numeros);
        
    }

    public static void NumerosPositivos(double[] numeros) {
        int contador= 0;
        
        for(int i= 0; i< numeros.length; i++){
            if(numeros[i]>= 0)
                contador++;
        }
        
        System.out.printf("%d valores positivos%n", contador);
        
    }
    
}

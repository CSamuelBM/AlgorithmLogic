package Seccion_2;

import java.util.Scanner;

public class Numeros_Impares {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n= cs.nextInt();
        
        Impar(n);
        
    }

    public static void Impar(int n) {
        
        for(int i= 1; i<= n; i++){
            if(i% 2!= 0)
                System.out.println(i);
        }
        
    }
    
}

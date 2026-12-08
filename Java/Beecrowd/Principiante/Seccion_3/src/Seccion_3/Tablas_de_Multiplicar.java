package Seccion_3;

import java.util.Scanner;

public class Tablas_de_Multiplicar {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n= cs.nextInt();
        
        Tablas(n);
        
    }

    public static void Tablas(int n) {

        for(int i= 1; i<= 10; i++)
            System.out.println(i+ " x "+ n+ " = "+ i*n);
        
    }
    
}

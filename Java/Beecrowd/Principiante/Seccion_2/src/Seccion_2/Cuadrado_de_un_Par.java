package Seccion_2;

import java.util.Scanner;

public class Cuadrado_de_un_Par {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n= cs.nextInt();
        
        Cuadrado(n);
        
    }

    public static void Cuadrado(int n) {

        for(int i= 1; i<= n; i++){
            if(i* i% 2== 0)
                System.out.printf("%d^2 = %d%n",i , i*i);
        }

    }
    
}

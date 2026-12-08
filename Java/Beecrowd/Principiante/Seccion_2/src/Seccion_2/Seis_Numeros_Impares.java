package Seccion_2;

import java.util.Scanner;

public class Seis_Numeros_Impares {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n= cs.nextInt();
        
        Impar(n);
        
    }

    public static void Impar(int n) {
     
        int cont= 0;
        
        while(cont!= 6){
            for(int i= n; i% 2!= 0; i++){
                System.out.println(i);
                cont ++;
            }
            n++;
        }
    }
    
}

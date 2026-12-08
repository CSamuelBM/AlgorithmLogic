package Seccion_2;

import java.util.Scanner;

public class Pares_Entre_Cinco_Numeros {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n[]= new int[5];
        
        for(int i= 0; i< n.length; i++)
            n[i]= cs.nextInt();
        
        Pares(n);
        
    }

    public static void Pares(int[] n) {

        int cont= 0;
        
        for(int i : n){
            if(i% 2== 0)
                cont ++;
        }
        
        System.out.printf("%d valores pares%n", cont);
        
    }
    
}

package Seccion_2;

import java.util.Scanner;

public class Par_Impar_Postivo_y_Negativo {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n[]= new int[5];
        
        for(int i= 0; i< n.length; i++)
            n[i]= cs.nextInt();
        
        QueEs(n);
        
    }

    public static void QueEs(int[] n) {

        int par= 0;
        int impar= 0;
        int positivo= 0;
        int negativo= 0;
        
        for(int i : n){
            
            if(i% 2== 0)
                par ++;
            else
                impar ++;
            
            if(i> 0)
                positivo ++;
            else if(i< 0)
                negativo ++;
            
        }
        
        System.out.printf("%d valor(es) par(es)%n", par);
        System.out.printf("%d valor(es) impar(es)%n", impar);
        System.out.printf("%d valor(es) positivo(s)%n", positivo);
        System.out.printf("%d valor(es) negativo(s)%n", negativo);
        
    }
    
}

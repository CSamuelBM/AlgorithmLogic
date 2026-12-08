package Seccion_3;

import java.util.Scanner;

public class Suma_de_Numeros_Consecutivos_Impares_II {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n= cs.nextInt();
        int x;
        int y;
        
        for(int i= 0; i< n; i++){
            x= cs.nextInt();
            y= cs.nextInt();
            Suma(x, y);
        }
        
    }

    public static void Suma(int x, int y) {
        int sum= 0;
        int aux;
        
        if(x> y){
            aux= x;
            x= y;
            y= aux;
        }
        
        for(int i= x+1; i< y; i++){
            if(i% 2!= 0)
                sum+= i;
        }
            
        System.out.println(sum);        
    }
    
}

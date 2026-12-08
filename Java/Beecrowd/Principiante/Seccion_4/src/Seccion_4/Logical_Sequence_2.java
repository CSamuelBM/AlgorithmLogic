package Seccion_4;

import java.util.Scanner;

public class Logical_Sequence_2 {
    
    public static void main(String[] args) {
        Scanner cs= new Scanner(System.in);
        
        int x= cs.nextInt();
        int y= cs.nextInt();
        
        Secuencia(x, y);
        
    }

    public static void Secuencia(int x, int y) {
        int cont= 1;
        
        for(int i= 1; i<= y; i++){
            
            if(cont== x){
                System.out.print(i);
                System.out.println();
                cont= 0;
            }
            else
                System.out.print(i+" ");
                
            cont++;
        }
        if(y% x!= 0)
            System.out.println();
        
    }
    
}

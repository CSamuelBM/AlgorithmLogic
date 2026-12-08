package Seccion_3;

import java.util.Scanner;

public class Several_Scores_with_Validation {
    
    public static void main(String[] args) {
        Scanner cs= new Scanner(System.in);
        
        float n;
        float X;
        boolean salir= false;
        int cont= 0;
        float sum= 0;
        
        while(!salir){
            n= cs.nextFloat();
            
            if(n< 0 || n> 10){
                System.out.println("nota invalida");
                cont-= 1;
            }
            else
                sum+= n;
            
            if(cont== 1){
                System.out.printf("media = %.2f%n", sum/ 2);
                
                System.out.println("novo calculo (1-sim 2-nao)");
                X= cs.nextFloat();
                while(X< 1 || X> 2){
                    System.out.println("novo calculo (1-sim 2-nao)");
                    X= cs.nextFloat();
                }
                if(X== 2)
                    salir= true;
                else if(X== 1){
                    sum= 0;
                    cont= -1;
                }
            }

            cont++;
        }
        
    }
    
}

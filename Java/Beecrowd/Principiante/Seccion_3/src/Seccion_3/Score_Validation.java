package Seccion_3;

import java.util.Scanner;

public class Score_Validation {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        float n;
        int valido= 0;
        float sum= 0;
        
        while(true){
            n= cs.nextFloat();
            
            if(n< 0 || n> 10){
                System.out.println("nota invalida");
                valido-= 1;
            }
            else
                sum+= n;
            
            if(valido== 1){
                System.out.printf("media = %.2f%n", sum/ 2);
                break;
            }
            
            valido++;
        }
        
    }
    
}

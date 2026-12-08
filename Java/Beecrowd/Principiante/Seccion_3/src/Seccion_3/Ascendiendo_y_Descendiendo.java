package Seccion_3;

import java.util.Scanner;

public class Ascendiendo_y_Descendiendo {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int X;
        int Y;
        
        while(true){
            X= cs.nextInt();
            Y= cs.nextInt();
            
            if(X== Y)
                break;
            
            if(X> Y)
                System.out.println("Decrescente");
            else
                System.out.println("Crescente");
            
        }
        
    }
    
}

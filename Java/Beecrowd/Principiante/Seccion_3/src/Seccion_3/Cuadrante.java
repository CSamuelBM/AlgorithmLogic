package Seccion_3;

import java.util.Scanner;

public class Cuadrante {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int X;
        int Y;
        
        while(true){
            X= cs.nextInt();
            Y= cs.nextInt();
            
            if(X== 0 || Y== 0)
                break;
            
            if(X> 0)
                Positivo(Y);
            else
                Negativo(Y);
            
        }
    }
    
    public static void Positivo(int Y){
        
        if(Y> 0)
            System.out.println("primeiro");
        else
            System.out.println("quarto");

    }

    public static void Negativo(int Y) {

        if(Y> 0)
            System.out.println("segundo");
        else
            System.out.println("terceiro");
        
    }
    
}

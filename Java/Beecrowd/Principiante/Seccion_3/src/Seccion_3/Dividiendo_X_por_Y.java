package Seccion_3;

import java.util.Scanner;

public class Dividiendo_X_por_Y {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int N= cs.nextInt();
        
        for(int i= 0; i< N; i++){
            int X= cs.nextInt();
            int Y= cs.nextInt();
            
            Division(X, Y);
            
        }
    }

    public static void Division(float X, float Y) {
        
        if(Y== 0)
            System.out.println("divisao impossivel");
        else
            System.out.printf("%.1f%n", X/ Y);
        
    }
    
}

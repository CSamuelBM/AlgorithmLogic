package Seccion_1;

import java.util.Scanner;

public class Extremadamente_Basico {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int A= cs.nextInt();
        int B= cs.nextInt();
        int X= Suma(A, B);
        
        System.out.println("X = "+ X);
        
    }
    
    public static int Suma(int A, int B){
        return A+ B;
    }
    
}

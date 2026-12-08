package Seccion_1;

import java.util.Scanner;

public class Suma_Simple {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int A= cs.nextInt();
        int B= cs.nextInt();
        int SOMA= Suma(A, B);
        
        System.out.println("SOMA = "+ SOMA);
        
    }
    
    public static int Suma(int A, int B){
        return A+ B;
    }
    
}

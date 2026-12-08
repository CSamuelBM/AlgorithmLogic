package Seccion_1;

import java.util.Scanner;

public class Diferencia {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int A= cs.nextInt();
        int B= cs.nextInt();
        int C= cs.nextInt();
        int D= cs.nextInt();
        
        System.out.println("DIFERENCA = "+ diferencia(A, B, C, D));
        
    }
    
    public static int diferencia(int A, int B, int C, int D){
        return (A* B)- (C* D);
    }
    
}

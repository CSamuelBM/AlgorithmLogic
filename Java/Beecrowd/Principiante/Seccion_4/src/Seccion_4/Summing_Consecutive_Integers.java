package Seccion_4;

import java.util.Scanner;

public class Summing_Consecutive_Integers {
    
    public static void main(String[] args) {
        Scanner cs= new Scanner(System.in);
        
        int A= cs.nextInt();
        int N= cs.nextInt();
        
        while(N<= 0)
            N= cs.nextInt();
        
        Suma(A, N);
        
    }

    public static void Suma(int A, int N) {
        int cont= 1;
        int sum= A;
        
        while(cont< N){
            A++;
            
            sum+= A;
            
            cont++;
        }
        System.out.println(sum);
    }
    
}

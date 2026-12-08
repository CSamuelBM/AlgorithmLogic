package Seccion_1;

import java.util.Scanner;

public class Prueba_de_Seleccion_1 {
    public static void main(String[] args) {
        Scanner cs= new Scanner(System.in);
        
        int A= cs.nextInt();
        int B= cs.nextInt();
        int C= cs.nextInt();
        int D= cs.nextInt();
        
        Acepto(A, B, C, D);
        
    }
    
    public static void Acepto(int A, int B, int C, int D){
      int suma1= C+ D;
      int suma2= A+ B;
      
        if(B> C && D> A && suma1> suma2 && C>= 0 && D>= 0 && A% 2== 0)
            System.out.println("Valores aceitos");
        else
            System.out.println("Valores nao aceitos");
    }
    
}

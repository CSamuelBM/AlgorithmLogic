package Seccion_2;

import java.util.Scanner;

public class Multiplos {
   
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int a= cs.nextInt();
        int b= cs.nextInt();
        
        EsMultipo(a, b);
        
    }

    public static void EsMultipo(int a, int b) {

        if(a% b== 0 || b% a== 0)
            System.out.println("Sao Multiplos");
        else
            System.out.println("Nao sao Multiplos");
    }
    
}

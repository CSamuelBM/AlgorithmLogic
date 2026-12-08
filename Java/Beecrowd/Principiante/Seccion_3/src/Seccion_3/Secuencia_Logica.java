package Seccion_3;

import java.util.Scanner;

public class Secuencia_Logica {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int N= cs.nextInt();
        boolean salir= false;
        int n= 1;
        int cont= 0;
        
        while(!salir){
            
            switch(cont){
                case 0:
                    Verif1(n, 1, " ");
                break;
                case 1:
                    Verif1(n, 2, " ");
                break;
                case 2:
                    Verif1(n, 3, "");
                    
                    System.out.println();
                break;
                case 3:
                    Verif1(n, 1, " ");
                break;
                case 4:
                    Verif2(n, 2, " ");
                break;
                case 5:
                    Verif2(n, 3, "");
                    
                    cont= -1;
                    n++;
                    System.out.println();
                break;
            }
            
            if(cont== -1 && n> N)
                salir= true;
            
            cont++;
        }
        
    }
    
    public static void Verif1(int n, int m, String s){
        System.out.printf("%.0f"+ s, Math.pow(n, m));
    }
    
    public static void Verif2(int n, int m, String s){
        System.out.printf("%.0f"+ s, Math.pow(n, m)+ 1);
    }
    
}

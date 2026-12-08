package Seccion_3;

import java.util.Scanner;

public class Squared_and_Cubic {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int N= cs.nextInt();
        boolean salir= false;
        int cont= 0;
        int n= 1;
        
        while(!salir){
            switch(cont){
                case 0:
                    Verif(n, 1, " ");
                break;
                case 1:
                    Verif(n, 2, " ");
                break;
                case 2:
                    Verif(n, 3, "");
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
    
    public static void Verif(int n, int m, String s){
        System.out.printf("%.0f"+ s, Math.pow(n, m));
    }
    
}

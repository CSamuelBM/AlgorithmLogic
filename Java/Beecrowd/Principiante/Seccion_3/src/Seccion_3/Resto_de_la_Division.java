package Seccion_3;

import java.util.Scanner;

public class Resto_de_la_Division {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int x= cs.nextInt();
        int y= cs.nextInt();
        
        if(VerifX(x, y)){
            int aux= x; 
            x= y;
            y= aux;
        }
        
        for(int i= x+1; i< y; i++){
            if(i% 5== 2 || i% 5== 3)
                System.out.println(i);
        }
        
    }

    public static boolean VerifX(int x, int y) {
        return x> y;
    }
    
}

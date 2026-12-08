package Seccion_3;

import java.util.Scanner;

public class Multiples_of_13 {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int x= cs.nextInt();
        int y= cs.nextInt();
        int sum= 0;
        
        if(VerifX(x, y)){
            int aux= x;
            x= y;
            y= aux;
        }
        
        for(int i= x; i<= y; i++){
            if(i% 13!= 0)
                sum+= i;
        }
        
        System.out.println(sum);
    }

    public static boolean VerifX(int x, int y) {
        return x> y;
    }
    
}

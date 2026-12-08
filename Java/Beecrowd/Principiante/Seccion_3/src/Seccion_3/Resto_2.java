package Seccion_3;

import java.util.Scanner;

public class Resto_2 {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n= cs.nextInt();
        
        Resto(n);
        
    }

    public static void Resto(int n) {

        for(int i= 1; i<= 10000; i++){
            if(i% n== 2)
                System.out.println(i);
        }  

    }
    
}

package Seccion_1;

import java.util.Scanner;

public class Esfera {

    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int R= cs.nextInt();
        
        System.out.printf("VOLUME = %.3f\n", volumen(R));
        
    }
    
    public static double volumen(int R){
        return (4.0/ 3)* 3.14159* Math.pow(R, 3);
    }
    
}

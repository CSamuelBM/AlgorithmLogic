package Seccion_1;

import java.util.Scanner;

public class Promedio_2 {
    
    public static void main(String[]args){
        
        Scanner cs= new Scanner(System.in);
        
        double A= cs.nextDouble();
        double B= cs.nextDouble();
        double C= cs.nextDouble();
        
        System.out.printf("MEDIA = %.1f\n", Promedio(A, B, C));
        
    }
    
    public static double Promedio(double A, double B, double C){
        double promedio= (A* 2)+ (B* 3)+ (C* 5);
        
        return promedio/ 10;
    }
    
}

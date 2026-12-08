package Seccion_1;

import java.util.Scanner;

public class Promedio_1 {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        double A= cs.nextDouble();
        double B= cs.nextDouble();
        
        System.out.printf("MEDIA = %.5f \n", Promedio(A, B));
        
    }
    
    public static double Promedio(double A, double B){
        double promedio= (A* 3.5)+(B* 7.5);
        
        return promedio/ 11;
    }
    
}

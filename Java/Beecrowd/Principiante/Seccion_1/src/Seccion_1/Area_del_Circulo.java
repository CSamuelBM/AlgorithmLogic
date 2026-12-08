package Seccion_1;

import java.util.Scanner;

public class Area_del_Circulo {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        double pi= 3.14159;
        double radio= cs.nextDouble();
        
        System.out.printf("A=%.4f \n", AreaCirculo(pi, radio));
        
    }
    
    public static double AreaCirculo(double pi, double radio){
        return pi* Math.pow(radio, 2);
    }
    
}

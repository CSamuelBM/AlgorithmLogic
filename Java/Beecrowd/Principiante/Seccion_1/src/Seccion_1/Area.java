package Seccion_1;

import java.util.Scanner;

public class Area {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        double A= cs.nextDouble();
        double B= cs.nextDouble();
        double C= cs.nextDouble();
        
        area(A, B, C);
        
    }
    
    public static void area(double A, double B, double C){
        double triangulo= (A* C)/ 2;
        double circulo= 3.14159* Math.pow(C, 2);
        double trapecio= ((A+ B)* C)/ 2;
        double cuadrado= B* B;
        double rectangulo= A* B;
        
        System.out.printf("TRIANGULO: %.3f\n", triangulo);
        System.out.printf("CIRCULO: %.3f\n", circulo);
        System.out.printf("TRAPEZIO: %.3f\n", trapecio);
        System.out.printf("QUADRADO: %.3f\n", cuadrado);
        System.out.printf("RETANGULO: %.3f\n", rectangulo);
    }
    
}

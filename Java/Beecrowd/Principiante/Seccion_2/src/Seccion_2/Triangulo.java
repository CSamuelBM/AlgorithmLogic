package Seccion_2;

import java.util.Scanner;

public class Triangulo {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        float a= cs.nextFloat();
        float b= cs.nextFloat();
        float c= cs.nextFloat();
        
        triangulo(a, b, c);
        
    }

    public static void triangulo(float a, float b, float c) {
        
        float desicion;
        
        if(a> b && a> c){
            desicion= b+c;
            verificar(a, a, b, c, desicion);
        }
        else if(b> a && b> c){
            desicion= a+c;
            verificar(b, a, b, c, desicion);
        }
        else{
            desicion= a+b;
            verificar(c, a, b, c, desicion);
        }
        
    }
    
    private static void verificar(float n, float a, float b, float c, float desicion){
        if(n!= desicion)
                System.out.printf("Perimetro = %.1f%n", a+ b+ c);
            else
                System.out.printf("Area = %.1f%n", ((a+ b)* c)/ 2);
    }
    
}

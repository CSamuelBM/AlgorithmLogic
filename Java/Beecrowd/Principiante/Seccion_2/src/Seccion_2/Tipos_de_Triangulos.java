package Seccion_2;

import java.util.Scanner;

public class Tipos_de_Triangulos {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        double a= cs.nextDouble();
        double b= cs.nextDouble();
        double c= cs.nextDouble();
       
        double aux= a;
        
        if(b> c && b> a){
            a= b;
            b= aux;
        }
        else{
            a= c;
            c= aux;
        }
        
        Tipo(a, b, c);
        
    }

    public static void Tipo(double a, double b, double c){
        
        if(a>= b+c)
            System.out.println("NAO FORMA TRIANGULO");
        
        else if(Math.pow(a, 2)== Math.pow(b, 2) + Math.pow(c, 2))
            System.out.println("TRIANGULO RETANGULO");
        else if(Math.pow(a, 2)> Math.pow(b, 2) + Math.pow(c, 2))
            System.out.println("TRIANGULO OBTUSANGULO");
        else if(Math.pow(a, 2)< Math.pow(b, 2) + Math.pow(c, 2))
            System.out.println("TRIANGULO ACUTANGULO");
        
        if(a== b&& a== c&& b== c)
            System.out.println("TRIANGULO EQUILATERO");
        else if(a== b|| a== c|| b== c)
            System.out.println("TRIANGULO ISOSCELES");
        
    }
    
}

package Seccion_1;

import java.util.Scanner;

public class Combustible_Gastado {
    
    public static void main(String[]args){
        
        Scanner cs= new Scanner(System.in);
        
        int horas= cs.nextInt();
        int velocidadMedia= cs.nextInt();
        
        System.out.printf("%.3f\n", combustible(horas, velocidadMedia));
        
    }
    
    public static double combustible(int horas, int velocidadMedia){
        return (velocidadMedia/ 12.0)* horas;
    }
    
}

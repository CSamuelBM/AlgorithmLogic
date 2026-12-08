package Seccion_2;

import java.util.Scanner;

public class Impuestos {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        float salario= cs.nextFloat();
        
        Impuesto(salario);
        
    }

    public static void Impuesto(float salario) {
        float tramo1= 0, tramo2= 0, tramo3= 0;
        
        if(salario>= 0 && salario<= 2000.00){
            System.out.println("Isento");
            return;
        }
        
        if(salario> 4500.00){
            tramo1= salario - 4500.00f;
            salario= salario- tramo1;
            tramo1= tramo1* .28f;
        }
        
        if(salario>= 3000.01 && salario<= 4500.00){
            tramo2= salario - 3000.00f;
            salario= salario- tramo2;
            tramo2= tramo2* .18f;
        }
        
        if(salario>= 2000.01 && salario<= 3000.00){
            salario= salario- 2000.00f;
            tramo3= salario* .08f;
        }
        
        float impuesto= tramo1+ tramo2+ tramo3;
        
        System.out.printf("R$ %.2f%n", impuesto);
        
    }
    
}

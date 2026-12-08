package Seccion_2;

import java.util.Scanner;

public class Incremento_Salarial {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        float salario= cs.nextFloat();
        
        Incremento(salario); 
        
    }

    public static void Incremento(float salario) {
        
        if(salario>= 0 && salario<= 400.00)
            Salario(salario, .15f, "15 %");
        else if(salario>= 400.01 && salario<= 800.00)
            Salario(salario, .12f, "12 %");
        else if(salario>= 800.01 && salario<= 1200.00)
            Salario(salario, .10f, "10 %");
        else if(salario>= 1200.01 && salario<= 2000.00)
            Salario(salario, .07f, "7 %");
        else
            Salario(salario, .04f, "4 %");
        
    }
    
    public static void Salario(float salario, float porcentaje, String porcen){
        
        float incremento;
        
        incremento= (salario* porcentaje);
            
        System.out.printf("Novo salario: %.2f%n", (incremento+ salario));
        System.out.printf("Reajuste ganho: %.2f%n", incremento);
        System.out.println("Em percentual: "+ porcen);
    }
    
}

package Seccion_1;

import java.util.Scanner;

public class Salario {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int numEmpleado= cs.nextInt();
        int numHoras= cs.nextInt();
        double montoPorHora= cs.nextDouble();
        
        System.out.println("NUMBER = "+ numEmpleado);
        System.out.printf("SALARY = U$ %.2f\n", salario(numHoras, montoPorHora));

    }
    
    public static double salario(int numHoras, double montoPorHora) {
        return numHoras* montoPorHora;
    }
    
}

package Seccion_1;

import java.util.Scanner;

public class Salario_Bonus {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        String nombre= cs.next();
        double salarioFijo= cs.nextDouble();
        double totalVentasMes= cs.nextDouble();
        
        System.out.printf("TOTAL = R$ %.2f\n", salario(salarioFijo, totalVentasMes));
        
    }
    
    public static double salario(double salarioFijo, double totalVentasMes) {
        return salarioFijo+ (totalVentasMes*15)/ 100;
    }
    
}

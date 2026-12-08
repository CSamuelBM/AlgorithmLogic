package Seccion_1;

import java.util.Scanner;

public class Calculo_Simple {
    
    public static void main(String[]args){
        
        Scanner cs= new Scanner(System.in);
        
        int codigo1= cs.nextInt();
        int cantidad1= cs.nextInt();
        double precio1= cs.nextDouble();
        
        int codigo2= cs.nextInt();
        int cantidad2= cs.nextInt();
        double precio2= cs.nextDouble();
        
        System.out.printf("VALOR A PAGAR: R$ %.2f\n", precioProducto(codigo1, cantidad1, precio1, codigo2,
                                                    cantidad2, precio2));
        
    }
    
    public static double precioProducto(int codigo1, int cantidad1, double precio1, 
                                        int codigo2, int cantidad2, double precio2){
        double precioFinal1= cantidad1* precio1;
        double precioFinal2= cantidad2* precio2;
        
        return precioFinal1+ precioFinal2;
        
    }
    
}

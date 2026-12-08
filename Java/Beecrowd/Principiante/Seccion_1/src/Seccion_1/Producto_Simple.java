package Seccion_1;

import java.util.Scanner;

public class Producto_Simple {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int a= cs.nextInt();
        int b= cs.nextInt();
        int PROD= Prod(a, b);
        
        System.out.println("PROD = "+ PROD);
        
    }
    
    public static int Prod(int a, int b){
        return a* b;
    }
    
}

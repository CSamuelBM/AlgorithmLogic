package Seccion_2;

import java.util.Scanner;

public class Snack {
    
    public static void main(String[] args) {
        Scanner cs= new Scanner(System.in);
        
        int X= cs.nextInt();
        int Y= cs.nextInt();
        
        Total(X, Y);
        
    }
    
    public static void Total(int X, int Y){
        switch(X){
            case 1:
                System.out.printf("Total: R$ %.2f\n", Y* (4.00));
              break;
            case 2:
                System.out.printf("Total: R$ %.2f\n", Y* (4.50));
              break;
            case 3:
                System.out.printf("Total: R$ %.2f\n", Y* (5.00));
              break;
            case 4:
                System.out.printf("Total: R$ %.2f\n", Y* (2.00));
              break;
            case 5:
                System.out.printf("Total: R$ %.2f\n", Y* (1.50));
              break;
        }
    }
    
}

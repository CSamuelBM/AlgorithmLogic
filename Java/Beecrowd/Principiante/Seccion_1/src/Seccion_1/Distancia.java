package Seccion_1;

import java.util.Scanner;

public class Distancia {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
     
        int autoY= cs.nextInt();
        
        System.out.println(minutos(autoY)+" minutos");
        
    }
    
    public static int minutos(int autoY){
        return autoY* 2;
    }
    
}

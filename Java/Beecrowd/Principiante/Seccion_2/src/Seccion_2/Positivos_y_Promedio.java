package Seccion_2;

import java.util.Scanner;

public class Positivos_y_Promedio {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        float n[]= new float[6];
        
        for(int i= 0; i< n.length; i++)
            n[i]= cs.nextFloat();
        
        positivo(n);
        
    }

    public static void positivo(float n[]) {
        int cont= 0;
        float pro= 0;
        
        for(float i : n){
            if(i> 0){
                cont ++;
                pro+= i;
            }
        }
        
        System.out.printf("%d valores positivos%n", cont);
        System.out.printf("%.1f%n", pro/ cont);
        
    }
    
}

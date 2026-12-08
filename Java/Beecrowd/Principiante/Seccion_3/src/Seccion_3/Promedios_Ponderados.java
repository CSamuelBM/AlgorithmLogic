package Seccion_3;

import java.util.Scanner;

public class Promedios_Ponderados {
    
    public static Scanner cs= new Scanner(System.in);
    
    public static void main(String[] args) {
        
        int n= cs.nextInt();
        
        Promedios(n);
        
    }

    public static void Promedios(int n) {

        while(n> 0){
            
            Ponderados();
         
            n--;
            
        }
        
    }
    
    private static void Ponderados(){
        
        float arr[]= new float[3];
        
        float cali1= 0;
        float cali2= 0;
        float cali3= 0;
        
        float prom;
        
        for(int i= 0; i< arr.length; i++)
            arr[i]= cs.nextFloat();
        
        for(int i= 0; i< arr.length; i++){
            
            cali1= arr[0]* 2;
            cali2= arr[1]* 3;
            cali3= arr[2]* 5;
            
        }
        
        prom= cali1+ cali2+ cali3;
        
        System.out.printf("%.1f%n", prom/ 10);
        
    }
    
}

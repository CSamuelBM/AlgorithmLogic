package Seccion_2;

import java.util.Scanner;

public class Intervalo_2 {
    
    public static Scanner cs= new Scanner(System.in);
    
    public static void main(String[] args) {
        
        int n= cs.nextInt();
        
        Intervalo(n);
        
    }

    public static void Intervalo(int n) {
        
        int arr[]= new int[n];
        int in= 0;
        int out= 0;
        
        for(int i= 0; i< n; i++)
            arr[i]= cs.nextInt();
        
        for(int i : arr){
            if(i>= 10 && i<= 20)
                in ++;
            else
                out ++;
        }
        
        System.out.printf("%d in%n", in);
        System.out.printf("%d out%n", out);
        
    }
    
}

package Seccion_3;

import java.util.Scanner;

public class Par_o_Impar {
    
    public static Scanner cs= new Scanner(System.in);
    
    public static void main(String[] args) {
        
        int n= cs.nextInt();
        
        ParImpar(n);
        
    }

    public static void ParImpar(int n) {
        
        int arr[]= new int[n];
        
        for(int i= 0; i< n; i++)
            arr[i]= cs.nextInt();
        
        for(int i : arr){
            
            if(i== 0)
                System.out.println("NULL");
            else if(i< 0)
                if(i% 2!= 0)
                    System.out.println("ODD NEGATIVE");
                else
                    System.out.println("EVEN NEGATIVE");
            else
                if(i% 2!= 0)
                    System.out.println("ODD POSITIVE");
                else
                    System.out.println("EVEN POSITIVE");
            
        }
        
    }
    
}

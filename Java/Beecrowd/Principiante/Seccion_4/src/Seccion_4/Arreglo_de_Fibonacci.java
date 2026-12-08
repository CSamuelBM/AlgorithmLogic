package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Arreglo_de_Fibonacci {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int t= Integer.parseInt(br.readLine());
        int n;
        int cont= 1;
        
        while(true){
            n= Integer.parseInt(br.readLine());
            
            System.out.printf("Fib(%d) = %d%n", n, Serie(n));
            
            if(cont== t)
                break;
            
            cont++;
        }
        
    }
    
    public static long Serie(int n){
        long a= 0;
        long b= 1;
        long c;
        
        if(n<= 1)
            return n;
        
        for(int i= 2; i<= n; i++){
            c= a+b;
            
            a= b;
            b= c;
        }
        
        return b;
    }
    
}

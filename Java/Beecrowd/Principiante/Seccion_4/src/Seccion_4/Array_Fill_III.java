package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array_Fill_III {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        double n= Double.parseDouble(br.readLine());
        int cont= 0;
        
        while(true){
            Array(n, cont);
            
            if(cont== 99)
                break;
            
            n/= 2;
            cont++;
        }
        
    }

    public static void Array(double n, int i) {
        System.out.printf("N[%d] = %.4f%n", i, n);
    }
}

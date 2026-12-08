package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array_fill_I {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int v= Integer.parseInt(br.readLine());
        
        Format(v);
        
    }

    public static void Format(int v) {
        int arr[]= new int[10];
        
        for(int i= 0; i< arr.length; i++){
            arr[i]= v;
            System.out.printf("N[%d] = %d%n", i, v);
            v*= 2;
        }
    }
    
}

package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array_Replacement_I {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int arr[]= new int[10];
        
        for(int i= 0; i< arr.length; i++){
            arr[i]= Integer.parseInt(br.readLine());
        }
        
        Formateo(arr);
    }
    
    public static void Formateo(int n[]){
        for(int i= 0; i< n.length; i++){
            if(n[i]<= 0){
                n[i]= 1;
            }
            System.out.printf("X[%d] = %d%n", i, n[i]);    
        }
    }
    
}

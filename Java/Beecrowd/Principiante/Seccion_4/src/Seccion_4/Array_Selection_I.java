package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array_Selection_I {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

        float arr[]= new float[100];
        
        for(int i= 0; i< arr.length; i++){
            arr[i]= Float.parseFloat(br.readLine());
        }
        
        Format(arr);
        
    }

    public static void Format(float[] arr) {
        
        for(int i= 0; i< arr.length; i++){
            if(arr[i]< 11)
                System.out.printf("A[%d] = %.1f%n", i, arr[i]);
        }
    }
    
}

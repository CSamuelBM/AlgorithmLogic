package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array_change_I {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int arr[]= new int[20];
        
        for(int i= 19; i>= 0; i--)
            arr[i]= Integer.parseInt(br.readLine());
        
        Format(arr);
        
    }

    public static void Format(int[] n) {
        for(int i= 0; i< n.length; i++)
            System.out.printf("N[%d] = %d%n", i, n[i]);
    }
}

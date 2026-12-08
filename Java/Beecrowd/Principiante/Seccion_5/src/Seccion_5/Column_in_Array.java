package Seccion_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Column_in_Array {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        float M[][]= new float[12][12];
        
        int n= Integer.parseInt(br.readLine());
        String ope= br.readLine();
        
        for(int i= 0; i< M.length; i++){
            for(int j= 0; j< M.length; j++){
                M[i][j]= Float.parseFloat(br.readLine());
            }
        }
        
        Array(M, ope, n);
        
    }

    public static void Array(float M[][], String ope, int n) {
        float sum= 0;
        
        for(int i= 0; i< M.length; i++)
            sum+= M[i][n];
        
        switch(ope){
            case "S":
                System.out.printf("%.1f%n", sum);
            break;
            case "M":
                System.out.printf("%.1f%n", sum/ M.length);
            break;
        }
    }
    
}

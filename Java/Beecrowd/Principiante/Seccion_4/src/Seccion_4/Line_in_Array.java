package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Line_in_Array {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int pos= Integer.parseInt(br.readLine());
        String ope= br.readLine();
        double mat[][]= new double[12][12];
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                mat[i][j]= Double.parseDouble(br.readLine());
            }
        }
        
        Array(mat, pos, ope);
        
    }

    public static void Array(double mat[][], int pos, String ope) {
        double arr[]= new double[12];
        double sum= 0;
        
        for(int i= 0; i< arr.length; i++){
            arr[i]= mat[pos][i];
        }
        
        for(double i: arr){
            sum+= i;
        }
        
        switch(ope){
            case "S":
                System.out.printf("%.1f%n", sum);
            break;
            case "M":
                System.out.printf("%.1f%n", sum/ arr.length);
            break;
        }
        
    }
    
}

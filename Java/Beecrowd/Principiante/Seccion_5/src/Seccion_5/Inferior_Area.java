package Seccion_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Inferior_Area {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        String ope= br.readLine();
        double mat[][]= new double[12][12];
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                mat[i][j]= Double.parseDouble(br.readLine());
            }
        }
        
        Array(mat, ope);
        
    }

    public static void Array(double mat[][], String ope) {
        int c= 11;
        int cont= 0;
        double sum= 0;
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                if( (i!= j && j> c) && i> j){
                    sum+= mat[i][j];
                    if(ope.equals("M"))
                        cont++;
                }
            }
            c--;
        }
        
        switch(ope){
            case "S":
                System.out.printf("%.1f%n", sum);
            break;
            case "M":
                 System.out.printf("%.1f%n", sum/ cont);
            break;
        }
        
    }
    
}
